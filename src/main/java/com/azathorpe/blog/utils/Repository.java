package com.azathorpe.blog.utils;

import com.azathorpe.blog.utils.anno.Column;
import com.azathorpe.blog.utils.anno.Entity;
import com.azathorpe.blog.utils.anno.Id;
import com.azathorpe.blog.utils.anno.func.ResultSetHandler;
import com.azathorpe.blog.utils.exception.EntityIdNotExistException;

import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

/**
 * 使用默认Getter&Setter
 *
 * @param <T> Entity
 * @param <E> 主键Type
 * @author Azathorpe
 */
public abstract class Repository<T, E> implements IRepository {
    private final Class<T> entityClass;

    static Properties props = new Properties();
    static boolean instanced = false;

    protected Repository(Class<T> entityClass) {
        this.entityClass = entityClass;
        if (!instanced)
            loadProperties();
    }

    public void loadProperties() {
        instanced = true;
        try {
            InputStream ras = this.getClass().getClassLoader().getResourceAsStream("config.properties");
            props.load(ras);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 查找所有
     *
     * @return All
     */
    public List<T> findAll() {
        return executeQuery("SELECT * FROM " + getSchemaName(), this::parseAll);
    }

    /**
     * 利用ResultSet解析所有 T
     */
    public List<T> parseAll(ResultSet resultSet) throws SQLException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        List<T> entities = new ArrayList<>();
        while (true) {
            T instance = instance(resultSet);
            if (instance == null)
                break;
            entities.add(instance);
        }
        return entities;
    }

    /**
     * 通过Id查找
     *
     * @param id id
     * @return T
     */
    public Optional<T> findById(E id) {
        return executeQuery(
                "SELECT * FROM " + getSchemaName() + " WHERE " + getId().getName() + " = ?",
                (rs) -> Optional.ofNullable(instance(rs)),
                id
        );
    }

    // DEL?

    /**
     * DELETE * FROM [TABLE_NAME] WHERE [ID] = ?
     *
     * @param id
     * @return
     */
    public boolean deleteById(E id) {
        Field idType = getId();
        try {
            return executeUpdate(
                    "DELETE * FROM " + getSchemaName() + " WHERE " + idType.getName() + " = ?", id) > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    // ADD

    /**
     * INSERT INTO [TABLE_NAME] (Field...) VALUES (VALUES...)
     *
     * @param entity
     * @return
     */
    public boolean add(T entity) {
        String sql = "INSERT INTO " + getSchemaName() + " ";
        // Column
        // 遍历所有字段
        StringBuilder column = new StringBuilder("(");
        StringBuilder value = new StringBuilder("(");
        List<Object> values = new ArrayList<>();

        try {
            Field[] df = entityClass.getDeclaredFields();
            for (Field f : df) {
                // 去掉Id行
                if (f.getAnnotation(Id.class) != null)
                    continue;
                String fieldName = f.getName();
//                if (f.getAnnotation(Column.class) != null && !f.getAnnotation(Column.class).name().isEmpty())
//                    fieldName = f.getAnnotation(Column.class).name();
                String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
                Method getterMethod = entityClass.getMethod(getterName);
                Object val = getterMethod.invoke(entity);

                column.append(fieldName).append(", ");
                value.append("?").append(", ");
                values.add(val);
            }
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        column.replace(column.length() - 2, column.length() - 1, ")");
        value.replace(value.length() - 2, value.length() - 1, ")");
        sql += column + " VALUES " + value;

        //exec
        System.out.println(sql);
        try {
            return executeUpdate(sql, values.toArray()) > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Integer> addWithIds(T entity) {
        String sql = "INSERT INTO " + getSchemaName() + " ";
        // Column
        // 遍历所有字段
        StringBuilder column = new StringBuilder("(");
        StringBuilder value = new StringBuilder("(");
        List<Object> values = new ArrayList<>();

        try {
            Field[] df = entityClass.getDeclaredFields();
            for (Field f : df) {
                // 去掉Id行
                if (f.getAnnotation(Id.class) != null)
                    continue;
                String fieldName = f.getName();
//                if (f.getAnnotation(Column.class) != null && !f.getAnnotation(Column.class).name().isEmpty())
//                    fieldName = f.getAnnotation(Column.class).name();
                String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
                Method getterMethod = entityClass.getMethod(getterName);
                Object val = getterMethod.invoke(entity);

                column.append(fieldName).append(", ");
                value.append("?").append(", ");
                values.add(val);
            }
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        column.replace(column.length() - 2, column.length() - 1, ")");
        value.replace(value.length() - 2, value.length() - 1, ")");
        sql += column + " VALUES " + value;

        //exec
        System.out.println(sql);
        try {
            return executeUpdateWithId(sql, values.toArray());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * UPDATE [TABLE_NAME] SET FIELD = ? ... WHERE id = ?
     *
     * @param entity
     * @param id     id 必须填写这个才能
     * @return
     */
    // MOD
    public boolean update(T entity, E id) {
        String sql = "UPDATE " + getSchemaName() + " SET ";

        StringBuilder column = new StringBuilder();
        List<Object> values = new ArrayList<>();

        try {
            Field[] df = entityClass.getDeclaredFields();
            for (Field f : df) {
                if (f.getAnnotation(Id.class) != null)
                    continue;
                String fieldName = f.getName();
//                if (f.getAnnotation(Column.class) != null && !f.getAnnotation(Column.class).name().isEmpty()) {
//                    fieldName = f.getAnnotation(Column.class).name();
//                } else {
                String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
                Method getterMethod = entityClass.getMethod(getterName);
                Object val = getterMethod.invoke(entity);

                // 获取所有值
                values.add(val);
                column.append(f.getName()).append(" = ? , ");
//                }
            }
            sql += column.substring(0, column.length() - 2);
            sql += "WHERE " + getId().getName() + " = ?";

            //TODO: log?
            System.out.println(sql);
            System.out.println(values);
            values.add(id);

            return executeUpdate(sql, values.toArray()) > 0;
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 通过resultSet获取单个条目 以实例化对象返回
     */
    public T instance(ResultSet resultSet)
            throws SQLException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        if (resultSet.next()) {
            T entity = entityClass.getDeclaredConstructor().newInstance();
            for (Field field : entityClass.getDeclaredFields()) {
                String fieldName = field.getName();
//                if (field.getAnnotation(Column.class) != null && !field.getAnnotation(Column.class).name().isEmpty())
//                    fieldName = field.getAnnotation(Column.class).name();
                String setterName =
                        "set" + Character.toUpperCase(field.getName().charAt(0)) + field.getName().substring(1);
                Method setterMethod = entityClass.getMethod(setterName, field.getType());
                Object value = resultSet.getObject(fieldName);
                setterMethod.invoke(entity, value);
            }
            return entity;
        }
        return null;
    }

    /**
     * 获取数据库的名字 如果没有设置的话 就返回类名小写
     *
     * @return
     */
    public String getSchemaName() {
        Entity entityAnnotation = entityClass.getAnnotation(Entity.class);
        if (entityAnnotation != null) {
            return entityAnnotation.schema();
        }
        return entityClass.getSimpleName().toLowerCase();
    }

    public Field getId() {
        Field[] declaredFields = entityClass.getDeclaredFields();
        for (Field field : declaredFields)
            if (field.isAnnotationPresent(Id.class))
                return field;
        throw new EntityIdNotExistException("Entity " + entityClass.getSimpleName() + " has no id annotation");
    }

    @Override
    public int executeUpdate(String sql, Object... parma) throws SQLException {
        Connection conn = createConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        for (int i = 0; i < parma.length; i++) {
            ps.setObject(i + 1, parma[i]);
        }
        int id = ps.executeUpdate();
        ps.close();
        conn.close();
        return id;
    }

    public List<Integer> executeUpdateWithId(String sql, Object... parma) throws SQLException {
        Connection conn = createConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        for (int i = 0; i < parma.length; i++) {
            ps.setObject(i + 1, parma[i]);
        }
        int affected = ps.executeUpdate();

        List<Integer> ids = new ArrayList<>();
        if (affected > 0) {
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    ids.add(rs.getInt(1));
                }
            }
        }

        ps.close();
        conn.close();
        return ids;
    }

    @Override
    public <R> R executeQuery(String sql, ResultSetHandler<R> handler, Object... parma) {
        try (Connection conn = createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < parma.length; i++)
                ps.setObject(i + 1, parma[i]);
            try (ResultSet rs = ps.executeQuery()) {
                return handler.accept(rs);
            }
        } catch (SQLException | InvocationTargetException | NoSuchMethodException | InstantiationException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Deprecated
    public ResultSet executeQuery(String sql, Object... parma) throws SQLException {
        Connection conn = createConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        for (int i = 0; i < parma.length; i++) {
            ps.setObject(i + 1, parma[i]);
        }
        ResultSet rs = ps.executeQuery();
        ps.close();
        conn.close();
        return rs;
    }

    @Override
    public Connection createConnection() {
        try {
            Class.forName(props.getProperty("driver"));
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e + props.getProperty("driver") + " not found");
        }

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(props.getProperty("url"), props.getProperty("username"), props.getProperty("password"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return conn;
    }
}
