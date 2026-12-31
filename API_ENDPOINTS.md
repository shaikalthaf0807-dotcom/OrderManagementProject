# Order Management Project | REST API Documentation

REST API endpoint reference based on the supplied `ItemController` and `OrderController` source code.

## Base URL

The paths below are relative to the application's host, port, and any configured context path. For example, if the application runs locally on port 8080 without a context path, the base URL is `http://localhost:8080`.

## Endpoint Summary

| Method | Path | Purpose | Request | Return type | Success status |
|---|---|---|---|---|---|
| POST | `/items/add` | Add an item | `AddItemRequestDTO` JSON | `ItemResponseDTO` | **201 Created** |
| GET | `/items` | List all items | None | `List<ItemResponseDTO>` | 200 OK (default) |
| GET | `/items/{id}` | Get item by ID | Path `id`: integer | `ItemResponseDTO` | 200 OK (default) |
| GET | `/items/byDiscount` | Filter by discount threshold | Optional query `discount`: number | `List<ItemResponseDTO>` | 200 OK (default) |
| DELETE | `/items/delete/{id}` | Delete item by ID | Path `id`: integer | `String` | 200 OK (default) |
| PUT | `/items/update/{id}` | Update item | Path `id` + `UpdateItemRequestDTO` JSON | `ItemResponseDTO` | 200 OK (default) |
| PUT | `/items/rating` | Update item rating | `UpdateRatingDTO` JSON | `ItemResponseDTO` | 200 OK (default) |
| POST | `/order` | Place an order | `OrderRequestDTO` JSON | `OrderResponseDTO` | 200 OK (default) |

> Default statuses assume successful Spring MVC handling without additional status configuration, filters, or exception handling. Error statuses require inspection of the global exception handler.

## Item APIs

### 1. Add an Item

- **Method:** `POST`
- **Path:** `/items/add`
- **Content-Type:** `application/json`
- **Request DTO:** `AddItemRequestDTO`
- **Response DTO:** `ItemResponseDTO`
- **Success:** `201 Created` (explicitly set with `HttpStatus.CREATED`)

The controller calls `itemService.addItem(addItemRequestDTO)`.

### 2. Get All Items

- **Method:** `GET`
- **Path:** `/items`
- **Response:** JSON array represented by `List<ItemResponseDTO>`

The controller calls `itemService.getAllItems()`.

### 3. Get Item by ID

- **Method:** `GET`
- **Path:** `/items/{id}`
- **Path parameter:** `id` (`int`, required)
- **Response DTO:** `ItemResponseDTO`
- **Example path:** `/items/1` (example ID only)

The controller calls `itemService.getItemById(id)`.

### 4. Get Items by Discount

- **Method:** `GET`
- **Path:** `/items/byDiscount`
- **Query parameter:** `discount` (`Double`, optional)
- **Response:** `List<ItemResponseDTO>`
- **Example path:** `/items/byDiscount?discount=10` (example value only)

The controller calls `itemService.getByDiscountGreaterThan(discount)`. Behavior when `discount` is omitted or null depends on the service implementation.

### 5. Delete an Item

- **Method:** `DELETE`
- **Path:** `/items/delete/{id}`
- **Path parameter:** `id` (`int`, required)
- **Response:** `String` returned by the service
- **Example path:** `/items/delete/1` (example ID only)

The controller calls `itemService.deleteByid(id)`. The exact response text is defined by the service.

### 6. Update an Item

- **Method:** `PUT`
- **Path:** `/items/update/{id}`
- **Path parameter:** `id` (`int`, required)
- **Content-Type:** `application/json`
- **Request DTO:** `UpdateItemRequestDTO`
- **Response DTO:** `ItemResponseDTO`

The controller calls `itemService.updateitem(id, updateItemRequestDTO)`.

### 7. Update an Item Rating

- **Method:** `PUT`
- **Path:** `/items/rating`
- **Content-Type:** `application/json`
- **Request DTO:** `UpdateRatingDTO`
- **Response DTO:** `ItemResponseDTO`

The controller calls `itemService.updateRatingOfItem(updateRatingDTO)`.

## Order API

### 8. Place an Order

- **Method:** `POST`
- **Path:** `/order`
- **Content-Type:** `application/json`
- **Request DTO:** `OrderRequestDTO`
- **Response DTO:** `OrderResponseDTO`
- **Success:** 200 OK by default (no explicit `201 Created` in the supplied controller)

The controller calls `orderService.placeOrders(orderRequestDTO)`.

## Example Requests

These commands demonstrate URLs and HTTP methods **only**. The DTO fields have not been supplied, so no request-body JSON is invented.

```bash
curl -i http://localhost:8080/items
curl -i http://localhost:8080/items/1
curl -i 'http://localhost:8080/items/byDiscount?discount=10'
curl -i -X DELETE http://localhost:8080/items/delete/1
```

For POST and PUT requests, send JSON matching the actual DTO class fields. Example skeleton (not a valid request until the fields are supplied):

```bash
curl -i -X POST http://localhost:8080/items/add \
  -H 'Content-Type: application/json' \
  -d '<JSON matching AddItemRequestDTO>'
```

Replace `localhost:8080` with the actual application address and port.

## Error Handling

The repository includes a global exception handler, but its code was not provided. Document exact HTTP error statuses and response bodies after reviewing `GlobalExceptionHandler.java` and the custom exceptions.

## Information Needed to Complete Examples

- `AddItemRequestDTO.java`
- `UpdateItemRequestDTO.java`
- `UpdateRatingDTO.java`
- `OrderRequestDTO.java`
- `ItemResponseDTO.java`
- `OrderResponseDTO.java`
- `GlobalExceptionHandler.java` (for error examples)

These files will establish accurate JSON field names, validation rules, response shapes, and error codes.

## Source

[OrderManagementProject](https://github.com/shaikalthaf0807-dotcom/OrderManagementProject)
