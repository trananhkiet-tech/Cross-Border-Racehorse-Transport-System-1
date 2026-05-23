import data from "./db.json";
import "./App.css";
function App(){
  return(
    <div className="container">
      <h1 className="title">Product List</h1>
      <div className="product-list">
      {
        data.products.map((product) => (
          <div key={product.id} className="card">
            <img src={product.image} alt={product.name} width="200px"/>
            <h2>{product.name}</h2>
            <p>{product.description}</p>
            <p className="old-price">{product.price}đ</p>
            <p className="current-price">{product.currentPrice}đ</p>
            
            <button className="btn">View Details</button>
            
          </div>
        ))
      }
    </div>
    </div>
  );
}
export default App;