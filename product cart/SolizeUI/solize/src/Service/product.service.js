import axios from 'axios';

const APL_URL = "http://localhost:8080";

class ProductService{

    saveProduct(product){
        return axios.post(APL_URL + "/saveProduct",product);
    }

    getAllProduct(product){
        return axios.get(APL_URL+"/");
    }

    getProductById(id){
        return axios.get(APL_URL+"/"+id);
    }

    deleteProduct(id){
        return axios.delete(APL_URL+"/deleteProduct/"+id);
    }

    editProduct(product){
        return axios.post(APL_URL+"/updateProduct/"+product.id, product);
    }
}

export default new ProductService;