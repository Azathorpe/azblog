<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录 - Azathorpe Blog</title>
    <style>
        * {
            box-sizing: border-box;
        }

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

        .field {
            margin-bottom: 16px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            font-size: 14px;
            color: #555;
        }

        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 10px 12px;
            border: 1px solid #d9d9d9;
            border-radius: 8px;
            font-size: 14px;
            outline: none;
            transition: border-color .2s;
        }

        input:focus {
            border-color: #409eff;
        }

        .captcha-row {
            display: flex;
            gap: 10px;
            align-items: center;
        }

        .captcha-row input {
            flex: 1;
        }

        .captcha-img {
            height: 40px;
            width: 120px;
            border: 1px solid #d9d9d9;
            border-radius: 8px;
            cursor: pointer;
            flex-shrink: 0;
            background: #f5f7fa;
            object-fit: cover;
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

        button:hover {
            background: #337ecc;
        }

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

        .msg.success {
            color: #2e9b4f;
        }

        .msg.error {
            color: #e34d4d;
        }

        .tip {
            margin-top: 16px;
            text-align: center;
            font-size: 13px;
            color: #888;
        }

        .tip a {
            color: #409eff;
            text-decoration: none;
        }
    </style>
</head>
<body>
<div class="card">
    <h2>登录</h2>

    <form id="loginForm" novalidate>
        <div class="field">
            <label for="username">用户名</label>
            <input id="username" name="username" type="text"
                   placeholder="输入用户名" required autocomplete="username">
        </div>

        <div class="field">
            <label for="password">密码</label>
            <input id="password" name="password" type="password"
                   placeholder="输入密码" required autocomplete="current-password">
        </div>

        <div class="field">
            <label for="captcha">验证码</label>
            <div class="captcha-row">
                <input id="captcha" name="captcha" type="text"
                       maxlength="6" placeholder="输入验证码" required>
                <img id="captchaImg" class="captcha-img"
                     src="/api/user/captcha"
                     alt="验证码" title="点击刷新"
                     onclick="refreshCaptcha()">
            </div>
        </div>

        <button type="submit" id="submitBtn">登录</button>
        <p class="msg" id="message"></p>
    </form>

    <p class="tip">还没账号？<a href="register.jsp">去注册</a></p>
</div>

<script>
    const form = document.getElementById('loginForm');
    const message = document.getElementById('message');
    const submitBtn = document.getElementById('submitBtn');
    const captchaImg = document.getElementById('captchaImg');

    function refreshCaptcha() {
        captchaImg.src = '/api/user/captcha?t=' + Date.now();
    }

    // 验证码模块还没接入时，图片会 404，这里兜底避免显示破图
    captchaImg.addEventListener('error', () => {
        captchaImg.alt = '验证码未接入';
    });

    function showMessage(text, type) {
        message.textContent = text;
        message.className = 'msg ' + (type || '');
    }

    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        const username = form.username.value.trim();
        const password = form.password.value;
        const captcha = form.captcha.value.trim();

        if (!username) {
            showMessage('请输入用户名', 'error');
            return;
        }
        if (!password) {
            showMessage('请输入密码', 'error');
            return;
        }
        if (!captcha) {
            showMessage('请输入验证码', 'error');
            return;
        }

        submitBtn.disabled = true;
        showMessage('登录中...', '');

        const params = new URLSearchParams();
        params.append('username', username);
        params.append('password', password);
        params.append('captcha', captcha);

        try {
            const resp = await fetch('/api/user/login', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'
                },
                body: params
            });

            const result = await resp.json();

            if (result.status) {
                showMessage('登录成功，正在跳转...', 'success');
                // 可选：本地存一份用户信息，方便前端渲染
                try {
                    localStorage.setItem('user', JSON.stringify(result.obj));
                } catch (e) {
                }
                setTimeout(() => {
                    window.location.href = 'index.jsp';
                }, 800);
            } else {
                showMessage(result.msg || '登录失败', 'error');
                refreshCaptcha(); // 失败后刷新验证码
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