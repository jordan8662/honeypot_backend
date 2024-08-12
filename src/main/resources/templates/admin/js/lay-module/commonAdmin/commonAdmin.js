layui.define(['jquery', 'table', 'layer'], function (exports) {
    "use strict";

    let $ = layui.$
        , table = layui.table
        , commonAdmin = {

        getAjax: function (param, successFunc, errorFunc, url) {
            $.ajax({
                type: "GET",
                url: url,
                contentType: "application/x-www.urlencoded;charset=utf-8",
                data: param,
                traditional: true,
                dataType: "json",
                success: function (res) {
                    let code = res['code'];
                    if (code !== 0) {
                        layer.alert(res.message);
                        return;
                    }

                    if (successFunc) {
                        successFunc.call(this, res.data);
                    }
                },
                error: function (message) {
                    if (errorFunc != null) {
                        errorFunc.call(this, message);
                    } else {
                        alert("请求失败");
                    }
                }
            });
        },

        postAjax: function (param, successFunc, errorFunc, url) {
            $.ajax({
                type: "POST",
                url: url,
                contentType: "application/json;charset=utf-8",
                data: JSON.stringify(param),
                dataType: "json",
                success: function (res) {
                    let code = res['code'];
                    if (code !== 0) {
                        layer.alert(res.message);
                        return;
                    }

                    if (successFunc) {
                        successFunc.call(this, res.data);
                    }
                },
                error: function (message) {
                    if (errorFunc != null) {
                        errorFunc.call(this, message);
                    } else {
                        alert("提交失败");
                    }
                }
            });
        },
        reload: function (tableId, tableParam) {
            table.reload(tableId, {
                page: {
                    curr: 1 //重新从第 1 页开始
                },
                where: tableParam
            })
        },

        refresh: function (tableId, tableParam) {
            var scrollTop = 0;
            var layuiTable = $('.layui-table-main');
            if (layuiTable != null && layuiTable.length > 0) {
                scrollTop = layuiTable[0].scrollTop;
            }

            table.reload(tableId, {
                where: tableParam
            })

            setTimeout(function () {
                if (layuiTable != null && layuiTable.length > 0) {
                    $('.layui-table-main').scrollTop(scrollTop)
                }
            }, 100)
        },

        init: function (tableId, tableParam, cols, extraParam, url, httpParam) {
            let contentType = "application/json";
            let finalMethod = "post";
            if (httpParam != null) {
                let method = httpParam.method;
                let type = httpParam.contentType;
                if (type === 'form') {
                    contentType = "x-www-form-urlencoded";
                }else if (type === 'json') {
                    contentType = "application/json";
                }

                if (method != null) {
                    finalMethod = method;
                }
            }
            var param = {
                id: tableId,
                elem: '#' + tableId,
                'method': finalMethod,
                'contentType': contentType,
                url: url == null ? '/admin/v1/api/db/getList' : url,
                where: tableParam,
                request: {
                    pageName: 'current',
                    limitName: 'pageSize'
                },
                toolbar: '#toolbarDemo',
                defaultToolbar: ['filter', 'exports', 'print', {
                    title: '提示',
                    layEvent: 'LAYTABLE_TIPS',
                    icon: 'layui-icon-tips'
                }],
                cols: cols,
                limits: [10, 15, 20, 25, 50, 100],
                limit: 15,
                page: true,
                skin: 'line',
                parseData: function (res) {
                    return {
                        "code": res.code, //解析接口状态
                        "msg": res.message, //解析提示文本
                        "count": res.data === null ? null : res.data.total, //解析数据长度
                        "data": res.data === null ? null : res.data.records //解析数据列表
                    }
                }
            };

            $.extend(param, extraParam);
            return table.render(param);
        },
        mintRecord: function (updateParam, successFunc) {
            this.postAjax(updateParam, successFunc, null, "/admin/v2/mint/mint_record");
        },
        sendReward: function (updateParam, successFunc) {
            this.getAjax(updateParam, successFunc, null, "/admin/v2/race/reward");
        },
        settleRace: function (updateParam, successFunc) {
            this.getAjax(updateParam, successFunc, null, "/admin/v2/race/settle_race");
        },
        updateData: function (updateParam, successFunc) {
            this.postAjax(updateParam, successFunc, null, "/admin/v1/api/db/update");
        },

        addData: function (addParam, successFunc) {
            this.postAjax(addParam, successFunc, null, "/admin/v1/api/db/add");
        },

        delData: function (delParam, successFunc) {
            this.postAjax(delParam, successFunc, null, "/admin/v1/api/db/del");
        },

        newInviter: function (param, successFunc) {
            this.getAjax(param, successFunc, null, "/admin/v1/inviter/newInviter");
        },

        getDetail: function (getParam, successFunc, errorFunc) {
            this.postAjax(getParam, successFunc, errorFunc, "/admin/v1/api/db/get");
        },

        getList: function (getParam, successFunc, errorFunc) {
            this.postAjax(getParam, successFunc, errorFunc, "/admin/v1/api/db/getList");
        },

        getDailyStatistics: function (getParam, successFunc, errorFunc) {
            this.postAjax(getParam, function (data) {
                if (successFunc != null) {
                    let echartData = {};
                    for (var key in data) {
                        let val = data[key];
                        let xData = [];
                        let yData = [];
                        for (let i = 0; i < val.length; i++) {
                            let datum = val[i];
                            xData.push(datum.createDate);
                            yData.push(datum.data);
                        }
                        echartData[key] = {"xData": xData, "yData": yData};
                    }
                    successFunc.call(this, data, echartData);
                }
            }, errorFunc, "/admin/v1/api/getDayStatis");
        },

        getHourStatistics: function (getParam, successFunc, errorFunc) {
            this.postAjax(getParam, function (data) {
                if (successFunc != null) {
                    let echartData = {};
                    for (var key in data) {
                        let val = data[key];
                        let xData = [];
                        let yData = [];

                        for (let i = 0; i < val.length; i++) {
                            let datum = val[i];
                            xData.push(datum.hour + ":00 ~ " + (datum.hour + 1) + ":00");
                            yData.push(datum.data);
                        }
                        echartData[key] = {"xData": xData, "yData": yData};
                    }
                    successFunc.call(this, data, echartData);
                }
            }, errorFunc, "/admin/v1/api/getHourStatis");
        },

        collectChoiceIds: function (tableId, idKey) {
            var datas = table.checkStatus(tableId).data;
            var res = []
            for (let i = 0; i < datas.length; i++) {
                var id = datas[i][idKey]
                res.push(id);
            }
            return res;
        }
    }

    exports('commonAdmin', commonAdmin);
})
