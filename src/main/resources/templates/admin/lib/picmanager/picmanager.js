function Picmanager(containerId, maxCount) {

    this.jqueryEle = $("#" + containerId);

    this.maxCount = maxCount;

    //改造div

    this.jqueryEle.empty();


    this.jqueryEle.addClass("atlas-box")

    this.removePic = function (pic) {

        this.jqueryEle.find("[data-url=" + pic + "]").remove();
    }

    this.collectPaths = function () {
        var res = []

        var elements = this.jqueryEle.find("[data-url]");

        elements.each(function () {
            res.push($(this).attr('data-url'))
        });

        return res;
    }

    this.getSizeStr = function () {
        var elements = this.jqueryEle.find("[data-url]");
        for (let i = 0; i < elements.length; i++) {
            let element = elements[i];
            let size = this.getNaturalSize(element);
            return size.width + "x" + size.height;
        }
        return "";
    }

    this.count = function () {
        return this.jqueryEle.find("[data-url]").length;
    }

    this.addFile = function (filePaths, isPic) {
        if (filePaths == null) {
            return;
        }
        var img_type = ['jpg','png','gif','bmp','jpeg'];

        // if (isPic == null) {
        //     isPic = true;
        // }
        if (!Array.isArray(filePaths)) {
            if (filePaths.trim() === '') {
                return;
            }
            filePaths = [filePaths];
        }


        var filename = filePaths[0].split('.');
        if (filePaths[0].indexOf("http") > -1) {
            if (img_type.includes(filename[3]))
                isPic = true;
        } else {
            if (img_type.includes(filename[1]))
                isPic = true;
        }

        let count = this.count();
        for (let i = 0; i < filePaths.length; i++) {
            count++;
            if (count > this.maxCount) {
                alert("当前文件已经达到可配置上限，请删除后再添加新文件")
                break;
            }

            var str = "<div class=\"atlas-outer\">";

            if (isPic) {
                str += "<img data-url=\"" + filePaths[i] + "\" class=\"atlas\" src=\"" + filePaths[i] + "\" />";
            } else {
                str += "<span data-url='" + filePaths[i] + "'>" + filePaths[i] + "</span>";
            }

            str += "<button type=\"button\" class=\"layui-btn atlas-del\">";

            str += "<i class=\"layui-icon\">&#xe67c;</i>删除";

            str += "</button>";

            str += "</div>";

            this.jqueryEle.append(str);
        }

        this.jqueryEle.find("button.atlas-del").click(function () {
            $(this).parent().remove();
        })
    }

    this.getNaturalSize = function (img) {
        let naturalWidth;
        let naturalHeight;
        if (window.naturalWidth && window.naturalHeight) {
            naturalWidth = img.naturalWidth;
            naturalHeight = img.naturalHeight;
        } else {   // 兼容IE8及以下版本
            var image = new Image();
            image.src = img.src;
            naturalWidth = image.width;
            naturalHeight = image.height;
        }
        return {height: naturalHeight, width: naturalWidth};
    }
}