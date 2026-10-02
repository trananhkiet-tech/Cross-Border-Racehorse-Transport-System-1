import ListOfOrchids from "../../data/ListOfOrchids.js";
import OrchidsCard from "./OrchidsCard";

function Orchids() {
    return (
        <div className="orchid-container">
            {ListOfOrchids.map((orchid) => (
                <OrchidsCard
                    key={orchid.id}
                    orchid={orchid}
                />
            ))}
        </div>
    );
}

export default Orchids;