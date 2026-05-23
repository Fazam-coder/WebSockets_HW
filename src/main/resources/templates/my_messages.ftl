<#import "layout.ftl" as l>

<@l.page title="Мои сообщения">
    <h2>Ваши отправленные сообщения</h2>
    <p><a href="/chat" class="btn btn-secondary">Вернуться в чат</a></p>

    <table class="table table-bordered mt-3">
        <thead><tr><th>Сообщение</th><th>Время</th><th>Действие</th></tr></thead>
        <tbody>
        <#list messages as msg>
            <tr>
                <td>${msg.content}</td>
                <td>${msg.formattedSentAt}</td>
                <td>
                    <form action="/chat/${msg.id}/delete" method="POST" style="display:inline;">
                        <button type="submit" class="btn btn-danger btn-sm">Удалить</button>
                    </form>
                </td>
            </tr>
        <#else>
            <tr><td colspan="3" class="text-center">Вы еще не отправляли сообщений.</td></tr>
        </#list>
        </tbody>
    </table>
</@l.page>