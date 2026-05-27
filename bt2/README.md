# Bai 2 - Gui don hang moi: POST hay PUT?

## Phan 1 - Ly thuyet

| Tieu chi | POST | PUT |
| --- | --- | --- |
| Muc dich | Tao tai nguyen moi hoac gui len server mot hanh dong xu ly | Cap nhat/thay the tai nguyen tai mot URI cu the |
| Idempotent | Khong idempotent. Gui lap lai co the tao nhieu don hang | Idempotent. Gui lap lai cung request toi cung URI cho cung ket qua cuoi |
| Khi nao dung | Client chua biet ID tai nguyen, server tu sinh ID | Client biet chinh xac URI/ID tai nguyen can tao hoac thay the |

Dong nghiep B dung. Truong hop nay client gui thong tin dat hang, con server tu sinh `orderId`, nen API phu hop la:

```http
POST /api/v1/orders
```

Neu dung `PUT /api/v1/orders` thi sai ve y nghia RESTful, vi PUT thuong cap nhat/thay the mot tai nguyen cu the, vi du `PUT /api/v1/orders/{orderId}`.

## Phan 2 - Thuc thi

Endpoint da trien khai:

```http
POST /api/v1/orders
Content-Type: application/json
```

Request body:

```json
{
  "customerName": "Nguyen Van A",
  "address": "Ha Noi",
  "productId": "P001",
  "quantity": 2
}
```

Response tra ve `Order` day du, co `orderId` duoc sinh bang `UUID`.
