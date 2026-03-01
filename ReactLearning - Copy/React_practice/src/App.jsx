import { Link,Route,Routes } from "react-router-dom";
import { Home } from "./components/Home";
import { Products } from "./components/Products";
import { Search } from "./components/Search";
import { Users } from "./components/Users";


 import React from 'react'

function App() {
  return (
     <>
    <div>
    <ul class="nav">
  <li class="nav-item">
    <a class="nav-link active" href="/">Home</a>
  </li>
  <li class="nav-item">
    <a class="nav-link" href="Products">Products</a>
  </li>
  <li class="nav-item">
    <a class="nav-link" href="search">Search</a>
  </li>
  <li class="nav-item">
    <a class="nav-link " href="Users">Users</a>
  </li>
 </ul>
 </div>
<div>
<Routes>
   <Route path="/" element = {<Home />}  />
   <Route path="/products" element = {<Products />}  />
   <Route path="/search" element = {<Search />}  />
   <Route path="/users" element = {<Users />}  />
  
</Routes>    
    </div>
    </>
  );
}

    
export default App;














































































