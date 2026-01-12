<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8"/>
        <title>Number Tools (MVC)</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                margin: 24px;
            }
            input[type=text] {
                width: 520px;
                padding: 8px;
            }
            button {
                padding: 8px 14px;
                margin-left: 6px;
            }
            .err {
                color: #b00020;
                margin-top: 12px;
            }
            .box {
                margin-top: 14px;
                padding: 12px;
                border: 1px solid #ddd;
                border-radius: 8px;
            }
            .row {
                margin: 8px 0;
            }
            .label {
                display:inline-block;
                width: 180px;
                font-weight: 600;
            }
            code {
                background: #f6f8fa;
                padding: 2px 6px;
                border-radius: 6px;
            }
        </style>
    </head>
    <body>

        <h2>Sắp xếp / Đảo ngược / Số nguyên tố / Min-Max / GCD-LCM</h2>

        <form action="<%=request.getContextPath()%>/numbers" method="post">
            <div class="row">
                <div class="label">Nhập dãy số:</div>
                <input type="text" name="nums"
                       value="<%= request.getAttribute("input") != null ? request.getAttribute("input") : "" %>"
                       placeholder="VD: 5 1 9 2 | hoặc 5,1,9,2 | hoặc 5; 1; 9; 2"/>
            </div>

            <div class="row">
                <div class="label">Tùy chọn:</div>
                <label>
                    <input type="checkbox" name="distinct" value="1"
                           <%= "1".equals(String.valueOf(request.getAttribute("distinct"))) ? "checked" : "" %> />
                    Loại bỏ trùng
                </label>
                &nbsp;&nbsp;
                <label>
                    <input type="checkbox" name="desc" value="1"
                           <%= "1".equals(String.valueOf(request.getAttribute("desc"))) ? "checked" : "" %> />
                    Sắp xếp giảm dần
                </label>
            </div>

            <div class="row">
                <button type="submit">Xử lý</button>
                <a href="<%=request.getContextPath()%>/numbers"><button type="button">Reset</button></a>
            </div>
        </form>

        <%
          String error = (String) request.getAttribute("error");
          Object resultObj = request.getAttribute("result");
        %>

        <% if (error != null) { %>
        <div class="err"><b>Lỗi:</b> <%= error %></div>
        <% } %>

        <% if (resultObj != null) {
            model.NumberModel r = (model.NumberModel) resultObj;
        %>
        <div class="box">
            <div class="row"><span class="label">Chuỗi hợp lệ:</span> <code><%= r.getNormalizedInput() %></code></div>
            <div class="row"><span class="label">Dãy (gốc):</span> <%= r.getOriginal() %></div>
            <div class="row"><span class="label">Sắp xếp:</span> <%= r.getSorted() %></div>
            <div class="row"><span class="label">Đảo ngược:</span> <%= r.getReversed() %></div>
            <div class="row"><span class="label">Số nguyên tố:</span> <%= r.getPrimes() %></div>
            <div class="row"><span class="label">Min / Max:</span> <%= r.getMin() %> / <%= r.getMax() %></div>
            <div class="row"><span class="label">GCD (cả dãy):</span> <%= r.getGcd() %></div>
            <div class="row"><span class="label">LCM (cả dãy):</span> <%= r.getLcm() %></div>
            <div class="row"><span class="label">Ghi chú:</span> <%= r.getNote() %></div>
        </div>
        <% } %>

    </body>
</html>
