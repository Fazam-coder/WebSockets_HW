<#import "layout.ftl" as l>

<@l.page title="Общий Чат">
    <div class="d-flex justify-content-between align-items-center">
        <h2>Добро пожаловать в чат, <span id="user-display">${username}</span>!</h2>
        <div>
            <a href="/chat/my" class="btn btn-info">Мои сообщения</a>
            <a href="/logout" class="btn btn-dark">Выйти</a>
        </div>
    </div>

    <div class="row mt-4">
        <div class="col-md-4">
            <div class="card p-3">
                <h5>Статус подключения</h5>
                <button id="connect" class="btn btn-success mb-2" disabled>Подключено</button>
                <div class="form-group mt-2">
                    <label for="message">Введите сообщение:</label>
                    <input type="text" id="message" class="form-control" placeholder="Текст...">
                    <button id="send" class="btn btn-primary mt-2 w-100" type="button">Отправить</button>
                </div>
            </div>
        </div>

        <div class="col-md-8">
            <h5>Лента сообщений в реальном времени</h5>
            <div style="max-height: 400px; overflow-y: auto;" class="border p-2">
                <table class="table table-sm">
                    <thead><tr><th>Автор</th><th>Текст</th><th>Время</th></tr></thead>
                    <tbody id="chat-box">
                    <#list messages as msg>
                        <tr>
                            <td><strong>${msg.author.username}</strong></td>
                            <td>${msg.content}</td>
                            <td><small class="text-muted">${msg.formattedSentAt}</small></td>
                        </tr>
                    </#list>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <script>
        let stompClient = null;

        function connect() {
            let socket = new SockJS('/ws');
            stompClient = Stomp.over(socket);
            stompClient.connect({}, function (frame) {
                console.log('Connected: ' + frame);
                stompClient.subscribe('/topic/messages', function (messageOutput) {
                    let msg = JSON.parse(messageOutput.body);
                    showMessage(msg);
                });
            });
        }

        function sendMessage() {
            let text = $("#message").val();
            if(text.trim() !== "") {
                stompClient.send("/app/send", {}, JSON.stringify({'content': text}));
                $("#message").val("");
            }
        }

        function showMessage(msg) {
            $("#chat-box").append(
                "<tr>" +
                "<td><strong>" + msg.author.username + "</strong></td>" +
                "<td>" + msg.content + "</td>" +
                "<td><small class='text-muted'>" + msg.formattedSentAt + "</small></td>" +
                "</tr>"
            );
        }

        $(function () {
            connect();
            $("#send").click(function () { sendMessage(); });
            $('#message').keypress(function (e) {
                if (e.which == 13) { sendMessage(); return false; }
            });
        });
    </script>
</@l.page>