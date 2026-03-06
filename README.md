# Buoc 1:
Chay container docker, vào thư mục chứa file docker-compose.yml và chạy: docker-compose up -d
# Buoc 2:
docker ps => thấy
mongo1
mongo2
mongo3
# Buoc 3:
Vào container mongo1: docker exec -it mongo1 mongosh
chạy lệnh (chỉ chạy 1 lần đầu tiên)

rs.initiate({
  _id: "rs0",
  members: [
    { _id: 0, host: "mongo1:27017" },
    { _id: 1, host: "mongo2:27017" },
    { _id: 2, host: "mongo3:27017" }
  ]
})
Kiểm tra: rs.status() => thấy primary vs secondary

# Buoc 4: Chạy File Main trong code để crud
# Buoc 5: Xem dl trong
Vào container mongodb: docker exec -it mongo1 mongosh
chọn db: use library_db
show collections => books,users,borrow_records
Xem dl: db.books.find() (cú pháp là db.[tên collections].find())
# Bước 6: Replica
tắt mongo 1: docker stop mongo1
chạy mongo 2( tự bầu primary mới)
docker exec -it mongo2 mongosh
rs.status() => thấy mongo2 hoặc 3 thành primary
# Bước 7: Dừng hệ thống
docker-compose down(Khong xóa dl cũ)
