import { useEffect } from "react";
import { Modal, Button, Form, Row, Col } from "react-bootstrap";
import { Formik, Field, ErrorMessage } from "formik";
import * as Yup from "yup";

const PRODUCT_TYPES = ["Laptop", "PC", "Tablet", "Phone", "Accessory"];

const validationSchema = Yup.object({
  name: Yup.string().required("Name is required"),
  description: Yup.string().required("Description is required"),
  type: Yup.string().required("Type is required"),
  price: Yup.number()
    .typeError("Price must be a number")
    .required("Price is required")
    .min(0, "Price must be >= 0"),
  currentPrice: Yup.number()
    .typeError("Current price must be a number")
    .required("Current price is required")
    .min(0, "Current price must be >= 0"),
});

const initialEmpty = {
  name: "",
  description: "",
  type: "",
  price: "",
  currentPrice: "",
};

function ProductModal({ show, onHide, onSubmit, product }) {
  const isEdit = !!product;

  const initialValues = product
    ? {
        name: product.name || "",
        description: product.description || "",
        type: product.type || "",
        price: product.price || "",
        currentPrice: product.currentPrice || "",
      }
    : initialEmpty;

  return (
    <Modal show={show} onHide={onHide} centered>
      <Modal.Header closeButton>
        <Modal.Title>{isEdit ? "Edit Product" : "Add Product"}</Modal.Title>
      </Modal.Header>

      <Formik
        initialValues={initialValues}
        validationSchema={validationSchema}
        onSubmit={onSubmit}
        enableReinitialize
      >
        {({ handleSubmit, handleChange, handleBlur, values, touched, errors }) => (
          <Form noValidate onSubmit={handleSubmit}>
            <Modal.Body>
              {/* Name */}
              <Form.Group as={Row} className="mb-3" controlId="name">
                <Form.Label column sm={4}>
                  Name <span className="text-danger">*</span>
                </Form.Label>
                <Col sm={8}>
                  <Form.Control
                    type="text"
                    name="name"
                    placeholder="Enter product name"
                    value={values.name}
                    onChange={handleChange}
                    onBlur={handleBlur}
                    isInvalid={touched.name && !!errors.name}
                  />
                  <Form.Control.Feedback type="invalid">
                    {errors.name}
                  </Form.Control.Feedback>
                </Col>
              </Form.Group>

              {/* Description */}
              <Form.Group as={Row} className="mb-3" controlId="description">
                <Form.Label column sm={4}>
                  Description <span className="text-danger">*</span>
                </Form.Label>
                <Col sm={8}>
                  <Form.Control
                    as="textarea"
                    rows={3}
                    name="description"
                    placeholder="Enter product description"
                    value={values.description}
                    onChange={handleChange}
                    onBlur={handleBlur}
                    isInvalid={touched.description && !!errors.description}
                  />
                  <Form.Control.Feedback type="invalid">
                    {errors.description}
                  </Form.Control.Feedback>
                </Col>
              </Form.Group>

              {/* Type */}
              <Form.Group as={Row} className="mb-3" controlId="type">
                <Form.Label column sm={4}>
                  Type <span className="text-danger">*</span>
                </Form.Label>
                <Col sm={8}>
                  <Form.Select
                    name="type"
                    value={values.type}
                    onChange={handleChange}
                    onBlur={handleBlur}
                    isInvalid={touched.type && !!errors.type}
                  >
                    <option value="">Select product type</option>
                    {PRODUCT_TYPES.map((t) => (
                      <option key={t} value={t}>
                        {t}
                      </option>
                    ))}
                  </Form.Select>
                  <Form.Control.Feedback type="invalid">
                    {errors.type}
                  </Form.Control.Feedback>
                </Col>
              </Form.Group>

              {/* Price */}
              <Form.Group as={Row} className="mb-3" controlId="price">
                <Form.Label column sm={4}>
                  Price <span className="text-danger">*</span>
                </Form.Label>
                <Col sm={8}>
                  <Form.Control
                    type="number"
                    name="price"
                    placeholder="Enter price"
                    value={values.price}
                    onChange={handleChange}
                    onBlur={handleBlur}
                    isInvalid={touched.price && !!errors.price}
                  />
                  <Form.Control.Feedback type="invalid">
                    {errors.price}
                  </Form.Control.Feedback>
                </Col>
              </Form.Group>

              {/* Current Price */}
              <Form.Group as={Row} className="mb-3" controlId="currentPrice">
                <Form.Label column sm={4}>
                  Current Price <span className="text-danger">*</span>
                </Form.Label>
                <Col sm={8}>
                  <Form.Control
                    type="number"
                    name="currentPrice"
                    placeholder="Enter current price"
                    value={values.currentPrice}
                    onChange={handleChange}
                    onBlur={handleBlur}
                    isInvalid={touched.currentPrice && !!errors.currentPrice}
                  />
                  <Form.Control.Feedback type="invalid">
                    {errors.currentPrice}
                  </Form.Control.Feedback>
                </Col>
              </Form.Group>
            </Modal.Body>

            <Modal.Footer>
              <Button variant="secondary" onClick={onHide}>
                Cancel
              </Button>
              <Button variant="primary" type="submit">
                {isEdit ? "Update Product" : "Add Product"}
              </Button>
            </Modal.Footer>
          </Form>
        )}
      </Formik>
    </Modal>
  );
}

export default ProductModal;
