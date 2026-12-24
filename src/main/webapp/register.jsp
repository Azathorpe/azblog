<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>注册 - Azathorpe Blog</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background: #f5f7fa;
            font-family: -apple-system, "Segoe UI", "Microsoft YaHei", sans-serif;
        }
        .card {
            width: 100%;
            max-width: 400px;
            background: #fff;
            padding: 32px 28px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, .08);
        }
        h2 {
            margin: 0 0 24px;
            text-align: center;
            color: #222;
            font-weight: 600;
        }
        .field { margin-bottom: 16px; }
        label {
            display: block;
            margin-bottom: 6px;
            font-size: 14px;
            color: #555;
        }
        input[type="text"],
        input[type="password"],
        input[type="email"],
        input[type="tel"] {
            width: 100%;
            padding: 10px 12px;
            border: 1px solid #d9d9d9;
            border-radius: 8px;
            font-size: 14px;
            outline: none;
            transition: border-color .2s;
        }
        input:focus { border-color: #409eff; }
        .gender-group {
            display: flex;
            gap: 16px;
            padding: 4px 0;
        }
        .gender-group label {
            display: flex;
            align-items: center;
            gap: 4px;
            margin: 0;
            cursor: pointer;
            font-size: 14px;
            color: #444;
        }
        button {
            width: 100%;
            padding: 11px;
            margin-top: 8px;
            border: none;
            border-radius: 8px;
            background: #409eff;
            color: #fff;
            font-size: 15px;
            cursor: pointer;
            transition: background .2s;
        }
        button:hover { background: #337ecc; }
        button:disabled {
            background: #a0cfff;
            cursor: not-allowed;
        }
        .msg {
            min-height: 20px;
            margin: 14px 0 0;
            text-align: center;
            font-size: 14px;
        }
        .msg.success { color: #2e9b4f; }
        .msg.error { color: #e34d4d; }
        .tip {
            margin-top: 16px;
            text-align: center;
            font-size: 13px;
            color: #888;
        }
        .tip a { color: #409eff; text-decoration: none; }
    </style>
</head>
<body>
<div class="card">
    <h2>注册账号</h2>

    <form id="registerForm" novalidate>
        <div class="field">
            <label for="username">用户名</label>
            <input id="username" name="username" type="text"
                   placeholder="3-20 位，字母/数字/下划线"
                   required minlength="3" maxlength="20" autocomplete="username">
        </div>

        <div class="field">
            <label for="password">密码</label>
            <input id="password" name="password" type="password"
                   placeholder="至少 6 位"
                   required minlength="6" autocomplete="new-password">
        </div>

        <div class="field">
            <label for="confirmPassword">确认密码</label>
            <input id="confirmPassword" name="confirmPassword" type="password"
                   placeholder="再输入一次密码" required autocomplete="new-password">
        </div>

        <div class="field">
            <label for="email">邮箱</label>
            <input id="email" name="email" type="email"
                   placeholder="example@mail.com" required>
        </div>

        <div class="field">
            <label for="phone">手机号</label>
            <input id="phone" name="phone" type="tel"
                   placeholder="11 位手机号" required maxlength="11"
                   pattern="^1[3-9]\d{9}$">
        </div>

        <div class="field">
            <label>性别</label>
            <div class="gender-group">
                <label><input type="radio" name="gender" value="1"> 男</label>
                <label><input type="radio" name="gender" value="2"> 女</label>
                <label><input type="radio" name="gender" value="0" checked> 保密</label>
            </div>
        </div>

        <button type="submit" id="submitBtn">注册</button>
        <p class="msg" id="message"></p>
    </form>

    <p class="tip">已有账号？<a href="login.jsp">去登录</a></p>
</div>

<script>
    const form = document.getElementById('registerForm');
    const message = document.getElementById('message');
    const submitBtn = document.getElementById('submitBtn');

    function showMessage(text, type) {
        message.textContent = text;
        message.className = 'msg ' + (type || '');
    }

    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        const username = form.username.value.trim();
        const password = form.password.value;
        const confirmPassword = form.confirmPassword.value;
        const email = form.email.value.trim();
        const phone = form.phone.value.trim();
        const gender = form.gender.value; // 字符串，后端 int 接收即可

        // 前端基础校验
        if (!/^[a-zA-Z0-9_]{3,20}$/.test(username)) {
            showMessage('用户名需为 3-20 位字母、数字或下划线', 'error');
            return;
        }
        if (password.length < 6) {
            showMessage('密码至少 6 位', 'error');
            return;
        }
        if (password !== confirmPassword) {
            showMessage('两次输入的密码不一致', 'error');
            return;
        }
        if (!/^1[3-9]\d{9}$/.test(phone)) {
            showMessage('手机号格式不正确', 'error');
            return;
        }

        submitBtn.disabled = true;
        showMessage('提交中...', '');

        // 注意：confirmPassword 不提交给后端
        const params = new URLSearchParams();
        params.append('username', username);
        params.append('password', password);
        params.append('email', email);
        params.append('phone', phone);
        params.append('gender', gender);

        try {
            const resp = await fetch('/api/user/register', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'
                },
                body: params
            });

            const result = await resp.json();

            if (result.status) {
                showMessage('注册成功，正在跳转登录...', 'success');
                setTimeout(() => { window.location.href = 'login.jsp'; }, 1200);
            } else {
                showMessage(result.msg || '注册失败', 'error');
                submitBtn.disabled = false;
            }
        } catch (err) {
            showMessage('网络错误：' + err.message, 'error');
            submitBtn.disabled = false;
        }
    });
</script>
</body>
</html>