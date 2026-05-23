<#import "layout.ftl" as l>

<@l.page title="Публичная история чата">
    <h2>Публичная история сообщений (Только просмотр)</h2>
    <p><a href="/login" class="btn btn-primary">Войти, чтобы общаться</a></p>

    <table class="table table-striped mt-3">
        <thead><tr><th>Автор</th><th>Сообщение</th><th>Время</th></tr></thead>
        <tbody>
        <#list messages as msg>
            <tr>
                <td><strong>${msg.author.username}</strong></td>
                <td>${msg.content}</td>
                <td>${msg.formattedSentAt}</td>
            </tr>
        </#list>
        </tbody>
    </table>
</@l.page>