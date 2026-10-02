import Button from 'react-bootstrap/Button';
import Card from 'react-bootstrap/Card';
import Modal from 'react-bootstrap/Modal';
import { useState } from 'react';
import "./Card.css";

function OrchidsCard({ orchid }) {

    const [show, setShow] = useState(false);

    const [selectOrchids, setSelectOrchids] = useState(null);

    const HandleClose = () => {
        setShow(false);
    };

    const HandleShow = () => {
        setSelectOrchids(orchid);
        setShow(true);
    };

    return (
        <>
            <div className="orchid-card">

                <Card style={{ width: '18rem' }}>

                    <Card.Img
                        className="orchid-image"
                        variant="top"
                        src={orchid.image}
                        alt="orchid-image"
                    />

                    <Card.Body>

                        <Card.Title className="orchid-title">
                            {orchid.name}
                        </Card.Title>

                        <Card.Text className="orchid-text">
                            Rating : {orchid.rating}<br />
                            color: {orchid.color}<br />
                            origin: {orchid.origin}<br />
                            category : {orchid.category}<br />
                        </Card.Text>

                        <Button
                            className="orchid-button"
                            variant="primary"
                            onClick={HandleShow}
                        >
                            Views Details
                        </Button>

                    </Card.Body>

                </Card>

            </div>

            <Modal
                className="Card-modal"
                show={show}
                onHide={HandleClose}
            >

                <Modal.Header closeButton>

                    <Modal.Title>
                        Orchid Details
                    </Modal.Title>

                </Modal.Header>

                <Modal.Body>

                    {selectOrchids && (
                        <>
                            <img
                                className="Modal-image"
                                src={selectOrchids.image}
                                alt={selectOrchids.name}
                            />

                            <div className="modal-info">

                                <div className="info-row">
                                    <span>Name:</span>
                                    <h6>{selectOrchids.name}</h6>
                                </div>

                                <div className="info-row">
                                    <span>Rating:</span>
                                    <h6>{selectOrchids.rating}</h6>
                                </div>

                                <div className="info-row">
                                    <span>Color:</span>
                                    <h6>{selectOrchids.color}</h6>
                                </div>

                                <div className="info-row">
                                    <span>Origin:</span>
                                    <h6>{selectOrchids.origin}</h6>
                                </div>

                                <div className="info-row">
                                    <span>Category:</span>
                                    <h6>{selectOrchids.category}</h6>
                                </div>

                            </div>
                        </>
                    )}

                </Modal.Body>

            </Modal>
        </>
    );
}

export default OrchidsCard;