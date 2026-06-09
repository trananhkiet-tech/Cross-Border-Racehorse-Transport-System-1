import { Modal, Button } from "react-bootstrap";
import { ExclamationTriangleFill } from "react-bootstrap-icons";

function DeleteModal({ show, onHide, onConfirm, productName }) {
  return (
    <Modal show={show} onHide={onHide} centered size="sm">
      <Modal.Header closeButton>
        <Modal.Title>Confirm Delete</Modal.Title>
      </Modal.Header>
      <Modal.Body className="text-center">
        <ExclamationTriangleFill size={32} className="text-warning mb-3" />
        <p className="mb-1">Are you sure you want to delete this product?</p>
        {productName && (
          <p className="fw-semibold text-danger mb-0">{productName}</p>
        )}
      </Modal.Body>
      <Modal.Footer className="justify-content-center">
        <Button variant="secondary" onClick={onHide}>
          Cancel
        </Button>
        <Button variant="danger" onClick={onConfirm}>
          Delete
        </Button>
      </Modal.Footer>
    </Modal>
  );
}

export default DeleteModal;
