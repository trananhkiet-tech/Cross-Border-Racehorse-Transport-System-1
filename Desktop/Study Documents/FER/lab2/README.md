# Lab 2 - Product Management App

React + Bootstrap + Formik + Yup

## Cài đặt & chạy

```bash
npm install
npm run dev
```

## Cấu trúc thư mục

```
src/
├── App.jsx                    # Component chính, fetch API, quản lý state
├── main.jsx                   # Entry point
└── components/
    ├── ProductModal.jsx       # Modal thêm/sửa sản phẩm (Formik + Yup)
    └── DeleteModal.jsx        # Modal xác nhận xoá
```

## Tính năng

- ✅ Hiển thị danh sách sản phẩm từ MockAPI
- ✅ Thêm sản phẩm mới (POST)
- ✅ Sửa sản phẩm (PUT) - form tự điền dữ liệu
- ✅ Xoá sản phẩm (DELETE) - có modal xác nhận
- ✅ Validation với Yup (tất cả trường đều required)
- ✅ Hiển thị lỗi validation ngay dưới từng input

## API

`https://687cf01d918b642243308292.mockapi.io/SE123456`

Fields: `name`, `description`, `type`, `price`, `currentPrice`
