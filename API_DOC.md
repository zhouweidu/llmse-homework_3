## Web 版AI 旅行规划师 API 接口文档

本文档详细说明后端服务提供的所有 API 接口，供前端开发人员使用。

## 1. 认证相关接口

### 1.1 用户登录

**请求路径**: `/login`
**请求方法**: `POST`
**请求头**: `Content-Type: application/json`
**请求体**:

```json
{
  "username": "string", // 用户名，不能为空
  "password": "string"  // 密码，不能为空
}
```

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": {
        "satoken": "979da8c2-36d3-4d87-bbcd-ddccb089293e"
    }
}
```

### 1.2 用户注册

**请求路径**: `/register`
**请求方法**: `POST`
**请求头**: `Content-Type: application/json`
**请求体**:
```json
{
  "username": "string", // 用户名，不能为空
  "password": "string"  // 密码，不能为空
}
```

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": "注册成功"
}
```

## 2. 旅行需求相关接口

> 注意：以下接口需要在请求头中携带登录令牌：`satoken: {satoken}`

### 2.1 AI 生成旅行计划

**请求路径**: `/travel-require/ai`
**请求方法**: `POST`
**请求头**: `Content-Type: application/json`, `satoken: {satoken}`
**请求体**:

```json
{
  "speech": "string"  // 语音文本内容，不能为空
}
```

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": {
        "budget": 3000,
        "days": 3,
        "destination": "西安",
        "peopleCount": 2,
        "planName": "历史文化之旅",
        "preferenceDetail": ""
    }
}
```

### 2.2 添加旅行需求

**请求路径**: `/travel-require`
**请求方法**: `POST`
**请求头**: `Content-Type: application/json`, `satoken: {satoken}`
**请求体**:

```json
{
  "budget": 0,               // 预算，不能为空
  "days": 0,                 // 天数，不能为空
  "destination": "string",  // 目的地，不能为空
  "peopleCount": 0,          // 人数，不能为空
  "planName": "string",     // 计划名称，不能为空
  "preferenceDetail": "string"  // 偏好详情，不能为空
}
```

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": {
        "id": 1,
        "userId": 1,
        "planName": "历史文化之旅",
        "destination": "西安",
        "days": 3,
        "budget": 3000,
        "peopleCount": 2,
        "preferenceDetail": "",
        "createTime": null,
        "updateTime": null
    }
}
```

### 2.3 获取旅行需求列表

**请求路径**: `/travel-require`
**请求方法**: `GET`
**请求头**: `satoken: {satoken}`
**请求参数**:

- `pageNo`: 页码，不能小于1
- `pageSize`: 每页数量，不能小于1

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": {
        "total": 1,
        "pages": 1,
        "list": [
            {
                "id": 1,
                "budget": 3000,
                "days": 3,
                "destination": "西安",
                "peopleCount": 2,
                "planName": "历史文化之旅",
                "preferenceDetail": "",
                "createTime": "2025-10-23 16:38:43"
            }
        ]
    }
}
```

## 3. 日程相关接口

> 注意：以下接口需要在请求头中携带登录令牌：`satoken: {satoken}`

### 3.1 AI 创建日程

**请求路径**: `/schedule/ai`
**请求方法**: `POST`
**请求头**: `Content-Type: application/json`, `satoken: {satoken}`
**请求体**:

```json
{
  "travelId": 0  // 旅行需求ID，不能为空
}
```

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": [
        {
            "itemType": "景点",
            "itemName": "外滩",
            "startTime": "2025-10-23 08:00:00",
            "endTime": "2025-10-23 10:00:00",
            "location": "上海市黄浦区外滩",
            "description": "在外滩散步，欣赏黄浦江两岸风光，感受上海的历史与现代交融。",
            "cost": 0
        },
        {
            "itemType": "餐厅",
            "itemName": "上海本帮菜馆",
            "startTime": "2025-10-23 11:30:00",
            "endTime": "2025-10-23 13:00:00",
            "location": "上海市黄浦区南京东路附近",
            "description": "品尝正宗的上海菜，如红烧肉、糖醋排骨，感受地道的上海风味。",
            "cost": 150
        },
        {
            "itemType": "交通",
            "itemName": "地铁",
            "startTime": "2025-10-23 13:30:00",
            "endTime": "2025-10-23 15:00:00",
            "location": "上海市黄浦区南京东路站至陆家嘴站",
            "description": "乘坐地铁前往陆家嘴，欣赏上海的现代都市风光。",
            "cost": 40
        },
        {
            "itemType": "景点",
            "itemName": "东方明珠塔",
            "startTime": "2025-10-23 15:30:00",
            "endTime": "2025-10-23 17:00:00",
            "location": "上海市浦东新区世纪大道1号",
            "description": "登上东方明珠塔，俯瞰上海的城市天际线，感受这座城市的繁华与壮丽。",
            "cost": 120
        },
        {
            "itemType": "住宿",
            "itemName": "经济型酒店",
            "startTime": "2025-10-24 00:00:00",
            "endTime": "2025-10-24 08:00:00",
            "location": "上海市浦东新区世纪大道附近",
            "description": "入住经济型酒店，方便后续的行程安排。",
            "cost": 300
        },
        {
            "itemType": "景点",
            "itemName": "豫园及城隍庙",
            "startTime": "2025-10-24 09:00:00",
            "endTime": "2025-10-24 11:30:00",
            "location": "上海市黄浦区豫园及城隍庙",
            "description": "游览豫园，感受古典园林的韵味，随后逛逛城隍庙，品尝当地的小吃。",
            "cost": 0
        },
        {
            "itemType": "餐厅",
            "itemName": "南翔馒头店",
            "startTime": "2025-10-24 12:00:00",
            "endTime": "2025-10-24 13:00:00",
            "location": "上海市黄浦区福佑路",
            "description": "品尝南翔小笼包，这是上海的传统名点，皮薄馅多，味道鲜美。",
            "cost": 40
        },
        {
            "itemType": "交通",
            "itemName": "出租车",
            "startTime": "2025-10-24 13:30:00",
            "endTime": "2025-10-24 14:30:00",
            "location": "上海市黄浦区豫园至南翔馒头店",
            "description": "乘坐出租车前往南翔馒头店，方便快捷。",
            "cost": 30
        },
        {
            "itemType": "景点",
            "itemName": "田子坊",
            "startTime": "2025-10-24 15:00:00",
            "endTime": "2025-10-24 17:00:00",
            "location": "上海市黄浦区泰康路210弄",
            "description": "漫步田子坊，感受上海的老弄堂文化，逛逛特色小店，购买一些纪念品。",
            "cost": 0
        },
        {
            "itemType": "住宿",
            "itemName": "经济型酒店",
            "startTime": "2025-10-25 00:00:00",
            "endTime": "2025-10-25 08:00:00",
            "location": "上海市黄浦区泰康路附近",
            "description": "继续入住经济型酒店，方便第二天的行程。",
            "cost": 300
        },
        {
            "itemType": "景点",
            "itemName": "上海科技馆",
            "startTime": "2025-10-25 09:30:00",
            "endTime": "2025-10-25 11:30:00",
            "location": "上海市浦东新区世纪大道2000号",
            "description": "参观上海科技馆，了解科技的发展和魅力，适合家庭游玩。",
            "cost": 0
        },
        {
            "itemType": "餐厅",
            "itemName": "新天地餐厅",
            "startTime": "2025-10-25 12:00:00",
            "endTime": "2025-10-25 13:30:00",
            "location": "上海市黄浦区新天地",
            "description": "在新天地品尝上海菜，同时享受新天地的时尚氛围和优质服务。",
            "cost": 180
        },
        {
            "itemType": "交通",
            "itemName": "地铁",
            "startTime": "2025-10-25 14:00:00",
            "endTime": "2025-10-25 15:00:00",
            "location": "上海市黄浦区新天地站至陆家嘴站",
            "description": "乘坐地铁前往陆家嘴，结束愉快的城市探险之旅。",
            "cost": 40
        }
    ]
}
```

### 3.2 创建日程

**请求路径**: `/schedule`
**请求方法**: `POST`
**请求头**: `Content-Type: application/json`, `satoken: {satoken}`
**请求体**:

```json
{
    "travelId": 1,
    "list": [
        {
            "itemType": "景点",
            "itemName": "外滩",
            "startTime": "2025-10-23 08:00:00",
            "endTime": "2025-10-23 10:00:00",
            "location": "上海市黄浦区外滩",
            "description": "在外滩散步，欣赏黄浦江两岸风光，感受上海的历史与现代交融。",
            "cost": 0
        },
        {
            "itemType": "餐厅",
            "itemName": "上海本帮菜馆",
            "startTime": "2025-10-23 11:30:00",
            "endTime": "2025-10-23 13:00:00",
            "location": "上海市黄浦区南京东路附近",
            "description": "品尝正宗的上海菜，如红烧肉、糖醋排骨，感受地道的上海风味。",
            "cost": 150
        },
        {
            "itemType": "交通",
            "itemName": "地铁",
            "startTime": "2025-10-23 13:30:00",
            "endTime": "2025-10-23 15:00:00",
            "location": "上海市黄浦区南京东路站至陆家嘴站",
            "description": "乘坐地铁前往陆家嘴，欣赏上海的现代天际线。",
            "cost": 40
        },
        {
            "itemType": "景点",
            "itemName": "东方明珠塔",
            "startTime": "2025-10-23 15:30:00",
            "endTime": "2025-10-23 17:00:00",
            "location": "上海市浦东新区世纪大道1号",
            "description": "登上东方明珠塔，俯瞰上海的城市风光。",
            "cost": 120
        },
        {
            "itemType": "住宿",
            "itemName": "陆家嘴地区酒店",
            "startTime": "2025-10-24 00:00:00",
            "endTime": "2025-10-24 08:00:00",
            "location": "上海市浦东新区陆家嘴",
            "description": "入住陆家嘴地区的酒店，便于前往东方明珠塔和其他景点。",
            "cost": 1000
        },
        {
            "itemType": "交通",
            "itemName": "出租车",
            "startTime": "2025-10-24 09:00:00",
            "endTime": "2025-10-24 10:30:00",
            "location": "上海市浦东新区陆家嘴至外滩",
            "description": "乘坐出租车前往外滩，欣赏夜幕下的外滩风光。",
            "cost": 80
        },
        {
            "itemType": "景点",
            "itemName": "南京路步行街",
            "startTime": "2025-10-24 11:00:00",
            "endTime": "2025-10-24 13:00:00",
            "location": "上海市黄浦区南京路",
            "description": "漫步南京路步行街，购物休闲，感受上海的繁华。",
            "cost": 0
        },
        {
            "itemType": "餐厅",
            "itemName": "新天地餐厅",
            "startTime": "2025-10-24 14:00:00",
            "endTime": "2025-10-24 16:00:00",
            "location": "上海市黄浦区新天地",
            "description": "在新天地品尝上海特色菜肴，如松鼠桂鱼、糖醋小排。",
            "cost": 200
        },
        {
            "itemType": "交通",
            "itemName": "地铁",
            "startTime": "2025-10-24 16:30:00",
            "endTime": "2025-10-24 18:00:00",
            "location": "上海市黄浦区南京东路站至陆家嘴站",
            "description": "乘坐地铁返回陆家嘴，结束愉快的城市探险之旅。",
            "cost": 40
        }
    ]
}
```

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": null
}
```

### 3.3 获取日程列表

**请求路径**: `/schedule`
**请求方法**: `GET`
**请求头**: `satoken: {satoken}`
**请求参数**:

- `travelId`: 旅行需求ID，不能为空

**响应示例**: 
```json
{
    "code": "200",
    "message": "成功",
    "result": [
        {
            "id": 1,
            "travelRequirementId": 1,
            "itemType": "景点",
            "itemName": "外滩",
            "startTime": "2025-10-23 08:00:00",
            "endTime": "2025-10-23 10:00:00",
            "location": "上海市黄浦区外滩",
            "description": "在外滩散步，欣赏黄浦江两岸风光，感受上海的现代与历史交融。",
            "cost": 0
        },
        {
            "id": 2,
            "travelRequirementId": 1,
            "itemType": "餐厅",
            "itemName": "上海本帮菜馆",
            "startTime": "2025-10-23 11:30:00",
            "endTime": "2025-10-23 13:00:00",
            "location": "上海市黄浦区南京东路附近",
            "description": "品尝上海本帮菜，如红烧肉、糖醋小排，感受地道的上海美食。",
            "cost": 80
        },
        {
            "id": 3,
            "travelRequirementId": 1,
            "itemType": "交通",
            "itemName": "地铁",
            "startTime": "2025-10-23 14:00:00",
            "endTime": "2025-10-23 16:00:00",
            "location": "上海市黄浦区南京东路站至陆家嘴站",
            "description": "乘坐地铁前往陆家嘴，欣赏上海的现代建筑风光。",
            "cost": 40
        },
        {
            "id": 4,
            "travelRequirementId": 1,
            "itemType": "景点",
            "itemName": "东方明珠塔",
            "startTime": "2025-10-23 16:30:00",
            "endTime": "2025-10-23 18:00:00",
            "location": "上海市浦东新区陆家嘴世纪大道1号",
            "description": "登上东方明珠塔，俯瞰上海城市全景，感受魔都的繁华。",
            "cost": 120
        },
        {
            "id": 5,
            "travelRequirementId": 1,
            "itemType": "住宿",
            "itemName": "陆家嘴附近酒店",
            "startTime": "2025-10-24 00:00:00",
            "endTime": "2025-10-24 08:00:00",
            "location": "上海市浦东新区陆家嘴",
            "description": "入住陆家嘴附近的酒店，方便游览和购物。",
            "cost": 400
        },
        {
            "id": 6,
            "travelRequirementId": 1,
            "itemType": "景点",
            "itemName": "南京路步行街",
            "startTime": "2025-10-24 09:00:00",
            "endTime": "2025-10-24 11:00:00",
            "location": "上海市黄浦区南京路",
            "description": "漫步南京路步行街，感受上海的繁华商业氛围。",
            "cost": 0
        },
        {
            "id": 7,
            "travelRequirementId": 1,
            "itemType": "餐厅",
            "itemName": "新天地餐厅",
            "startTime": "2025-10-24 12:00:00",
            "endTime": "2025-10-24 13:30:00",
            "location": "上海市黄浦区新天地",
            "description": "在新天地品尝上海特色菜肴，如松鼠桂鱼、糖醋排骨。",
            "cost": 150
        },
        {
            "id": 8,
            "travelRequirementId": 1,
            "itemType": "交通",
            "itemName": "出租车",
            "startTime": "2025-10-24 14:00:00",
            "endTime": "2025-10-24 14:30:00",
            "location": "上海市黄浦区新天地至南京路步行街",
            "description": "乘坐出租车前往南京路步行街，方便游客购物。",
            "cost": 30
        },
        {
            "id": 9,
            "travelRequirementId": 1,
            "itemType": "景点",
            "itemName": "豫园",
            "startTime": "2025-10-24 16:00:00",
            "endTime": "2025-10-24 17:30:00",
            "location": "上海市黄浦区豫园",
            "description": "游览豫园，欣赏古典园林建筑，体验江南园林风光。",
            "cost": 0
        },
        {
            "id": 10,
            "travelRequirementId": 1,
            "itemType": "餐厅",
            "itemName": "豫园小吃",
            "startTime": "2025-10-24 18:00:00",
            "endTime": "2025-10-24 19:30:00",
            "location": "上海市黄浦区豫园附近",
            "description": "在豫园附近品尝上海特色小吃，如南翔馒头、小笼包。",
            "cost": 70
        },
        {
            "id": 11,
            "travelRequirementId": 1,
            "itemType": "交通",
            "itemName": "地铁",
            "startTime": "2025-10-25 08:00:00",
            "endTime": "2025-10-25 10:00:00",
            "location": "上海市黄浦区豫园站至上海火车站",
            "description": "乘坐地铁前往上海火车站，为返程做准备。",
            "cost": 40
        },
        {
            "id": 12,
            "travelRequirementId": 1,
            "itemType": "景点",
            "itemName": "上海博物馆",
            "startTime": "2025-10-25 10:30:00",
            "endTime": "2025-10-25 12:30:00",
            "location": "上海市黄浦区人民广场",
            "description": "参观上海博物馆，观赏历史文物、艺术珍品。",
            "cost": 0
        },
        {
            "id": 13,
            "travelRequirementId": 1,
            "itemType": "餐厅",
            "itemName": "上海特色烧烤",
            "startTime": "2025-10-25 13:00:00",
            "endTime": "2025-10-25 14:30:00",
            "location": "上海市黄浦区淮海中路附近",
            "description": "在淮海中路品尝上海特色烧烤，感受上海的夜生活。",
            "cost": 100
        },
        {
            "id": 14,
            "travelRequirementId": 1,
            "itemType": "交通",
            "itemName": "出租车",
            "startTime": "2025-10-25 15:00:00",
            "endTime": "2025-10-25 15:30:00",
            "location": "上海市黄浦区淮海中路至上海火车站",
            "description": "乘坐出租车前往上海火车站，结束愉快的城市探险之旅。",
            "cost": 30
        }
    ]
}
```

## 4. 密钥接口

**请求路径**: `/secret`
**请求方法**: `GET`
**请求头**: `Content-Type: application/json`, `satoken: {satoken}`

**响应示例**: 

```json
{
    "code": "200",
    "message": "成功",
    "result": {
        "gdJsKey": "2acf3e77e6d9640d8cc8fa23efcab362",
        "gdJsSecret": "bf6bfc1959123aa933ec1a3f211bc2d7",
        "gdWebKey": "7ac7bfc7be4a88a378659a30960c3572"
    }
}
```

## 5. 通用响应格式

所有接口返回的响应格式统一为：

```json
{
  "code": "200",      // 状态码，"200"表示成功，其他为错误码
  "message": "成功", // 状态消息
  "result": any       // 响应数据，根据接口不同而变化
}
```

## 6. 认证说明

除了登录和注册接口外，所有其他接口都需要进行身份验证。前端需要在请求头中携带登录成功后获取的 token：

```
satoken: {satoken}
```

其中 `{satoken}` 是登录或注册接口返回的 `satoken` 值。

## 7. 数据类型说明

### 7.1 日期时间格式

所有日期时间类型的字段均为：`yyyy-MM-dd HH:mm:ss`

### 7.2 分页数据结构

分页接口返回的数据结构包含以下字段：
- `list`: 当前页的数据列表
- `total`: 总记录数
- `pages`: 总页数

## 8. 错误码说明

系统使用统一的错误码体系，具体错误码定义可参考系统中的 `ExceptionEnum` 枚举类。

