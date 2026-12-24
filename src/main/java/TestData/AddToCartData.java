package TestData;

/**
 * Request body for the add-to-cart API.
 *
 * The API uses "_id" for both the user ID and the nested product ID, so the
 * Java property names deliberately retain the leading underscore.
 */
public class AddToCartData {

    private String _id;
    private Product product;

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public static class Product {

        private String _id;
        private String productAddedBy;
        private String productCategory;
        private String productDescription;
        private String productFor;
        private String productImage;
        private String productName;
        private Integer productPrice;
        private String productRating;
        private Boolean productStatus;
        private String productSubCategory;
        private String productTotalOrders;
        private Integer __v;

        public String get_id() {
            return _id;
        }

        public void set_id(String _id) {
            this._id = _id;
        }

        public String getProductAddedBy() {
            return productAddedBy;
        }

        public void setProductAddedBy(String productAddedBy) {
            this.productAddedBy = productAddedBy;
        }

        public String getProductCategory() {
            return productCategory;
        }

        public void setProductCategory(String productCategory) {
            this.productCategory = productCategory;
        }

        public String getProductDescription() {
            return productDescription;
        }

        public void setProductDescription(String productDescription) {
            this.productDescription = productDescription;
        }

        public String getProductFor() {
            return productFor;
        }

        public void setProductFor(String productFor) {
            this.productFor = productFor;
        }

        public String getProductImage() {
            return productImage;
        }

        public void setProductImage(String productImage) {
            this.productImage = productImage;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public Integer getProductPrice() {
            return productPrice;
        }

        public void setProductPrice(Integer productPrice) {
            this.productPrice = productPrice;
        }

        public String getProductRating() {
            return productRating;
        }

        public void setProductRating(String productRating) {
            this.productRating = productRating;
        }

        public Boolean getProductStatus() {
            return productStatus;
        }

        public void setProductStatus(Boolean productStatus) {
            this.productStatus = productStatus;
        }

        public String getProductSubCategory() {
            return productSubCategory;
        }

        public void setProductSubCategory(String productSubCategory) {
            this.productSubCategory = productSubCategory;
        }

        public String getProductTotalOrders() {
            return productTotalOrders;
        }

        public void setProductTotalOrders(String productTotalOrders) {
            this.productTotalOrders = productTotalOrders;
        }

        public Integer get__v() {
            return __v;
        }

        public void set__v(Integer __v) {
            this.__v = __v;
        }
    }
}
