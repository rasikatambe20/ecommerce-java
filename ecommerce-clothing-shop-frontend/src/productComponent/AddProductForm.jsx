import { useState, useEffect } from "react";
import axios from "axios";
import { ToastContainer, toast } from "react-toastify";
import { useNavigate } from "react-router-dom";

const AddProductForm = () => {
  const [categories, setCategories] = useState([]);
  const [suppliers, setSuppliers] = useState([]);

  let navigate = useNavigate();

  const retrieveAllCategories = async () => {
    const response = await axios.get("http://localhost:8080/api/category/all");
    return response.data;
  };

  const retrieveAllSuppliers = async () => {
    const response = await axios.get(
      "http://localhost:8080/api/user/supplier/all"
    );
    return response.data;
  };

  useEffect(() => {
    const getAllCategories = async () => {
      const allCategories = await retrieveAllCategories();
      if (allCategories) {
        setCategories(allCategories.categories);
      }
    };

    const getAllSuppliers = async () => {
      const allSuppliers = await retrieveAllSuppliers();
      if (allSuppliers) {
        setSuppliers(allSuppliers.users);
      }
    };

    getAllSuppliers();
    getAllCategories();
  }, []);

  const [selectedPhoto, setSelectedPhoto] = useState(null);
  const [selectedPhoto2, setSelectedPhoto2] = useState(null);
  const [selectedPhoto3, setSelectedPhoto3] = useState(null);
  const [selectedPhoto4, setSelectedPhoto4] = useState(null);
  const [product, setProduct] = useState({
    title: "",
    description: "",
    price: "",
    quantity: "",
    categoryId: "",
    supplierId: "",
    purchasePrice: "",
  });

  const handleInput = (e) => {
    setProduct({ ...product, [e.target.name]: e.target.value });
  };

  const saveProduct = (e) => {
    e.preventDefault();
    if (product.categoryId === "" || product.categoryId === "0") {
      toast.error("Select Product Category", {
        position: "top-center",
        autoClose: 1000,
        hideProgressBar: false,
        closeOnClick: true,
        pauseOnHover: true,
        draggable: true,
        progress: undefined,
      });
    } else if (product.supplierId === "" || product.supplierId === "0") {
      toast.error("Select Supplier", {
        position: "top-center",
        autoClose: 1000,
        hideProgressBar: false,
        closeOnClick: true,
        pauseOnHover: true,
        draggable: true,
        progress: undefined,
      });
    } else {
      const formData = new FormData();
      formData.append("image", selectedPhoto);
      formData.append("image2", selectedPhoto2);
      formData.append("image3", selectedPhoto3);
      formData.append("image4", selectedPhoto4);
      formData.append("title", product.title);
      formData.append("description", product.description);
      formData.append("price", product.price);
      formData.append("quantity", product.quantity);
      formData.append("categoryId", product.categoryId);
      formData.append("supplierId", product.supplierId);
      formData.append("purchasePrice", product.purchasePrice);

      axios
        .post("http://localhost:8080/api/product/add", formData)
        .then((resp) => {
          let response = resp.data;

          if (response.success) {
            toast.success(response.responseMessage, {
              position: "top-center",
              autoClose: 1000,
              hideProgressBar: false,
              closeOnClick: true,
              pauseOnHover: true,
              draggable: true,
              progress: undefined,
            });

            setTimeout(() => {
              navigate("/home");
            }, 2000); // Redirect after 3 seconds
          } else if (!response.success) {
            toast.error(response.responseMessage, {
              position: "top-center",
              autoClose: 1000,
              hideProgressBar: false,
              closeOnClick: true,
              pauseOnHover: true,
              draggable: true,
              progress: undefined,
            });
            setTimeout(() => {
              window.location.reload(true);
            }, 2000); // Redirect after 3 seconds
          } else {
            toast.error("It Seems Server is down!!!", {
              position: "top-center",
              autoClose: 1000,
              hideProgressBar: false,
              closeOnClick: true,
              pauseOnHover: true,
              draggable: true,
              progress: undefined,
            });
            setTimeout(() => {
              window.location.reload(true);
            }, 2000); // Redirect after 3 seconds
          }
        })
        .catch((error) => {
          console.error(error);
          toast.error("It seems server is down", {
            position: "top-center",
            autoClose: 1000,
            hideProgressBar: false,
            closeOnClick: true,
            pauseOnHover: true,
            draggable: true,
            progress: undefined,
          });
          setTimeout(() => {
            window.location.reload(true);
          }, 1000); // Redirect after 3 seconds
        });
    }
  };

  return (
    <div className="auth-background">
      <div class="mt-2 d-flex aligns-items-center justify-content-center">
        <div
          class="card form-card border-color custom-bg"
          style={{ width: "50rem" }}
        >
          <div className="card-header bg-color  text-center">
            <h5 class="card-title text-white">Add Product</h5>
          </div>
          <div class="card-body text-color">
            <form className="row g-3">
              <div class="col-md-6 mb-3">
                <label for="title" class="form-label">
                  <b>Product Title</b>
                </label>
                <input
                  type="text"
                  class="form-control"
                  id="title"
                  name="title"
                  onChange={handleInput}
                  value={product.title}
                  required
                />
              </div>

              <div className="col-md-6 mb-3">
                <label className="form-label">
                  <b>Category</b>
                </label>

                <select
                  name="categoryId"
                  onChange={handleInput}
                  className="form-control"
                  required
                >
                  <option value="">Select Category</option>

                  {categories.map((category) => {
                    return (
                      <option value={category.id}> {category.title} </option>
                    );
                  })}
                </select>
              </div>

              <div class="col-md-12 mb-3">
                <label for="description" class="form-label">
                  <b>Product Description</b>
                </label>
                <textarea
                  class="form-control"
                  id="description"
                  name="description"
                  rows="3"
                  onChange={handleInput}
                  value={product.description}
                  required
                />
              </div>

              <div class="col-md-6 mb-3">
                <label for="quantity" class="form-label">
                  <b>Product Quantity</b>
                </label>
                <input
                  type="number"
                  class="form-control"
                  id="quantity"
                  name="quantity"
                  onChange={handleInput}
                  value={product.quantity}
                  required
                />
              </div>

              <div className="col-md-6 mb-3">
                <label>
                  <b>Suppliers</b>
                </label>
                <select
                  onChange={handleInput}
                  className="form-control"
                  name="supplierId"
                >
                  <option value="">Select Suppliers</option>

                  {suppliers.map((supplier) => {
                    return (
                      <option value={supplier.id}>
                        {supplier.firstName + " " + supplier.lastName}
                      </option>
                    );
                  })}
                </select>
              </div>

              <div class="col-md-6 mb-3">
                <label for="price" class="form-label">
                  <b>Product Selling Price</b>
                </label>
                <input
                  type="number"
                  class="form-control"
                  id="price"
                  name="price"
                  onChange={handleInput}
                  value={product.price}
                  required
                />
              </div>

              <div class="col-md-6 mb-3">
                <label for="price" class="form-label">
                  <b>Product Purchase Price</b>
                </label>
                <input
                  type="number"
                  class="form-control"
                  id="purchasePrice"
                  name="purchasePrice"
                  onChange={handleInput}
                  value={product.purchasePrice}
                  required
                />
              </div>

              <div class="col-md-6 mb-3">
                <label for="formFile" class="form-label">
                  <b> Select Product Image 1</b>
                </label>
                <input
                  class="form-control"
                  type="file"
                  id="formFile"
                  name="photo"
                  value={product.photo}
                  onChange={(e) => setSelectedPhoto(e.target.files[0])}
                  required
                />
              </div>

              <div class="col-md-6 mb-3">
                <label for="formFile" class="form-label">
                  <b> Select Product Image 2</b>
                </label>
                <input
                  class="form-control"
                  type="file"
                  id="formFile"
                  name="photo"
                  value={product.photo}
                  onChange={(e) => setSelectedPhoto2(e.target.files[0])}
                  required
                />
              </div>
              <div class="col-md-6 mb-3">
                <label for="formFile" class="form-label">
                  <b> Select Product Image 3</b>
                </label>
                <input
                  class="form-control"
                  type="file"
                  id="formFile"
                  name="photo"
                  value={product.photo}
                  onChange={(e) => setSelectedPhoto3(e.target.files[0])}
                  required
                />
              </div>
              <div class="col-md-6 mb-3">
                <label for="formFile" class="form-label">
                  <b> Select Product Image 4</b>
                </label>
                <input
                  class="form-control"
                  type="file"
                  id="formFile"
                  name="photo"
                  value={product.photo}
                  onChange={(e) => setSelectedPhoto4(e.target.files[0])}
                  required
                />
              </div>

              <div className="d-flex aligns-items-center justify-content-center">
                <button
                  type="submit"
                  class="btn bg-color custom-bg-text"
                  onClick={saveProduct}
                >
                  Add Product
                </button>
                <ToastContainer />
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  );
};

export default AddProductForm;
