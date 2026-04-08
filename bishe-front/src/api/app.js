import request from '@/utils/request'

export function getHome() {
  return request({
    url: '/app/home',
    method: 'get'
  })
}

export function getNotice(noticeId) {
  return request({
    url: '/app/notices/' + noticeId,
    method: 'get'
  })
}

export function listActivities(query) {
  return request({
    url: '/app/activities',
    method: 'get',
    params: query
  })
}

export function signupActivity(activityId) {
  return request({
    url: `/app/activities/${activityId}/signup`,
    method: 'post'
  })
}

export function signinActivity(activityId, data) {
  return request({
    url: `/app/activities/${activityId}/signin`,
    method: 'post',
    data: data
  })
}

export function getSigninTicket(activityId) {
  return request({
    url: `/app/activities/${activityId}/signin-ticket`,
    method: 'get'
  })
}

export function getLeaderboard(limit) {
  return request({
    url: '/app/leaderboard',
    method: 'get',
    params: { limit }
  })
}

export function getProfile() {
  return request({
    url: '/app/profile',
    method: 'get'
  })
}

export function getSignups(query) {
  return request({
    url: '/app/signups',
    method: 'get',
    params: query
  })
}

export function cancelSignup(signupId) {
  return request({
    url: `/app/signups/${signupId}/cancel`,
    method: 'put'
  })
}

export function getWarnings() {
  return request({
    url: '/app/signins/warnings',
    method: 'get'
  })
}
