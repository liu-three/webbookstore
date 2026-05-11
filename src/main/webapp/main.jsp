<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <link href="css/bootstrap.min.css" rel="stylesheet"/>
    <link href="css/style.css" rel="stylesheet"/>
    <title>网上书店</title>
</head>
<body onload="initAJAX();showCategory()">
<div class="modal fade" id="myModal">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header"></div>
            <div class="modal-body"></div>
            <div class="modal-footer"></div>
        </div>
    </div>
</div>

<div class="header">
    <div class="container">
        <div class="row">
            <div class="login span4">
                <h1><a href=""> 欢迎来到<strong>我的</strong>书店</a>
                    <span class="red">.</span></h1>
            </div>
            <div class="links span8">
                <a class="login" href="login.html" rel="tooltip" data-placement="bottom" data-toggle="modal" data-target="#myModal"></a>
                <a class="register" href="" rel="tooltip" data_placement="bottom"></a>
            </div>
        </div>
    </div>
</div>

<div class="row">
    <div class="col-md-3">
        <ul class="nav nav-list" id="categorylist">
        </ul>
    </div>

    <div class="col-md-9" id="book">
    </div>
</div>

<script src="js/jquery.min.js" ></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/commons.js"></script>
<script language="JavaScript">
    var xmlHttp;
    // 必须有这个函数！初始化XMLHttpRequest对象
    function initAJAX() {
        if (window.XMLHttpRequest) {
            // IE7+, Firefox, Chrome, Opera, Safari
            xmlHttp = new XMLHttpRequest();
        } else {
            // IE6, IE5
            xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
        }
    }
    function showCategory() {
        xmlHttp.open("GET","category",true);
        xmlHttp.onreadystatechange = function () {
            if(xmlHttp.readyState==4) {
                var data = xmlHttp.responseText;
                var obj = JSON.parse(data);
                var listHtml = "<li class=\"nav-header\">书籍类别</li>\n" ;
                for(var i in obj){
                    listHtml += "<li>\n" +
                        " <a href=\"javascript:showBook("+ obj[i].id + ")\">"+obj[i].name+"</a>\n" +
                        "           </li>"
                }
                document.getElementById("categorylist").innerHTML=listHtml;
            }
        }
        xmlHttp.send();
    }

    function showBook(categoryID) {
        xmlHttp.open("GET", "getBookByCategoryID?id="+categoryID, true);
        xmlHttp.onreadystatechange = function () {
            if (xmlHttp.readyState == 4 && xmlHttp.status == 200) {
                var data = xmlHttp.responseText;
                var obj = JSON.parse(data);
                var listbook = '';

                for(var i = 0; i < obj.length; i++){
                    var bookname = obj[i].name;
                    var desc = obj[i].description;
                    // 🔴 自动生成图片名：分类ID*100 + 序号(从1开始)
                    var imageName = "book" + (obj[i].category_id * 100 + (i+1)) + ".jpg";

                    // 安全处理
                    if(desc) {
                        if(desc.length > 20) {
                            desc = desc.substring(0,17) + "...";
                        }
                    } else {
                        desc = "";
                    }

                    listbook += '<div class="col-sm-6 col-md-3">' +
                        '<div class="thumbnail">' +
                        '<img src="images/' + imageName + '" alt="'+bookname+'" style="height:150px; object-fit:cover;">' +
                        '<div class="caption">' +
                        '<h4 style="font-size:14px; font-weight:bold;">' + bookname + '</h4>' +
                        '<p style="font-size:12px; color:#666;">' + desc + '</p>' +
                        '<p>' +
                        '<a href="#" class="btn btn-primary btn-sm" role="button">加入购物车</a> ' +
                        '<a href="#" class="btn btn-default btn-sm" role="button">查看详情</a>' +
                        '</p>' +
                        '</div>' +
                        '</div>' +
                        '</div>';
                }
                document.getElementById("book").innerHTML = listbook;
            }
        };
        xmlHttp.send();
    }
</script>
</body>
</html>
