//用户管理
function updateUserStatus(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/user/update_status?uid='+param.uid+'&status='+param.status, null , successFunc, errorFunc);
}
//视频相关
function selectAlbumList(lang, successFunc, errorFunc) {
    formAjax('GET', 'admin/page/video/api/album_list/' + lang, {}, successFunc, errorFunc, false);
}

function selectUploadPerson(lang, successFunc, errorFunc) {
    formAjax('GET', 'admin/page/video/api/spirit_list', {}, successFunc, errorFunc, false);
}

function videoEdit(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/video/api/edit', param, successFunc, errorFunc);
}

function getOneVideoLang(param, successFunc, errorFunc) {
    formAjax('GET', 'admin/page/video/api/get_one?videoId=' + param.videoId + '&lang=' + param.lang, {}, successFunc, errorFunc);
}

function updateVideoStatus(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/video/api/update_status?videoId=' + param.videoId + "&status=" + param.status, '', successFunc, errorFunc);
}

function updateVodPath(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/video/api/update_vod_path', param, successFunc, errorFunc);
}

function updVodSubtitle(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/subtitle/updata_subtitle', param, successFunc, errorFunc);
}

function selectOneAlbumRecord(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/video/api/get_record', param, successFunc, errorFunc);
}

function synAliVideo(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/video/api/syn_vod_Local', param, successFunc, errorFunc);
}

//专辑
function selectAlbumRecord(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/album/get_record', param, successFunc, errorFunc);
}

function updateAblumStatus(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/album/is_up', param, successFunc, errorFunc);
}

function getOneAlbum(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/album/get_one', param, successFunc, errorFunc);
}

function upsetAlbum(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/album/upset', param, successFunc, errorFunc);
}

//资源位
function upsetResourceInfo(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/info/edit', param, successFunc, errorFunc);
}

function getOneResourceInfo(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/info/info', param, successFunc, errorFunc);
}

function updateResourceInfoStatus(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/info/update_status?resourceId=' + param.resourceId + "&status=" + param.status, '', successFunc, errorFunc);
}

//资源位-内容
function getOneResourceDetail(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/detail/get/' + param.id, '', successFunc, errorFunc);
}

function delResourceDetail(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/detail/del', param, successFunc, errorFunc);
}

function addResourceDetail(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/detail/add', param, successFunc, errorFunc);
}

function updateResourceDetail(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/detail/modify', param, successFunc, errorFunc);
}

function updateResourceDetailStatus(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/detail/update_status?id=' + param.id + "&status=" + param.status, param, successFunc, errorFunc);
}

function AdminInviteCodeDelete(param, successFunc, errorFunc) {
    formAjax('GET', 'admin/register/delete?code=' + param,null, successFunc, errorFunc);
}

//精灵相关
function attaSpiritEdit(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/atta_spirit/edit', param, successFunc, errorFunc);
}

function getOneAttaSpirit(param, successFunc, errorFunc) {
    formAjax('GET', 'admin/page/atta_spirit/get_one?id=' + param.id, {}, successFunc, errorFunc);
}

//弹幕
function updateDanMuStatus(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/message/update_status', param, successFunc, errorFunc);
}

function selectVideoList(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/video/api/list', param, successFunc, errorFunc, false);
}

//评论
function updatePinglunStatus(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/comment/update_status', param, successFunc, errorFunc);
}

//影评
function updateyingPingStatus(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/commovie/update_status', param, successFunc, errorFunc);
}

//权益设置
function getConfigMesg(key, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/power/config/get_config/' + key, '', successFunc, errorFunc);
}

function updateConfigMesg(param, successFunc, errorFunc) {
    formAjax('POST', 'admin/power/config/update_config', param, successFunc, errorFunc);
}
//商品管理
function deleteGoods(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/commodity/trash', param, successFunc, errorFunc);
}
function updateSta(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/commodity/update_status', param, successFunc, errorFunc);
}
function commodityAdd(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/commodity/add', param, successFunc, errorFunc);
}
function commodityEdit(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/commodity/edit', param, successFunc, errorFunc);
}
//直播-频道
function channelUpdateStatus(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/live-channel/is_up', param, successFunc, errorFunc);
}
function channelUpset(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/live-channel/upset', param, successFunc, errorFunc);
}
//直播-节目单
function programUpset(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/live-program/upset', param, successFunc, errorFunc);
}
function programDel(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/live-program/del', param, successFunc, errorFunc);
}
function programMaxDate(channelId, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/live-program/get_max_date/' + channelId, '', successFunc, errorFunc);
}
function programVideoList(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/live-program/video_list', param, successFunc, errorFunc);
}
function programCheckPreprocessStatus(videoId, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/live-program/check_video_status/'+videoId, '', successFunc, errorFunc);
}
function getOneProgramInfo(params, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/live-program/get_one', params, successFunc, errorFunc);
}
function playNowProgramInfo(params, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/live-program/switch', params, successFunc, errorFunc);
}
//活动
function activityUpset(param, successFunc, errorFunc) {
    jsonAjax('POST', 'admin/page/activity/upset', param, successFunc, errorFunc);
}
function activityGetOne(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/activity/get_one/' + param.activityId + '/' + param.language, null, successFunc, errorFunc);
}
function activityUpdateStatus(param, successFunc, errorFunc) {
    jsonAjax('GET', 'admin/page/activity/update_status/' + param.id + '/' + param.status, null, successFunc, errorFunc);
}
function formAjax(method, url, param, successFunc, errorFunc) {
    $.ajax({
        type: method,
        url: "/" + url,
        contentType: "application/x-www-form-urlencoded;charset=utf-8",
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
}

function jsonAjax(method, url, param, successFunc, errorFunc, async) {
    $.ajax({
        type: method,
        url: "/" + url,
        contentType: "application/json;charset=utf-8",
        data: JSON.stringify(param),
        dataType: "json",
        async: async == undefined ? true : async,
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
}
