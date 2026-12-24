package pojo;

import TestData.AddToCartData;

public class AddToCartDataBuild {

    private static AddToCartData defaultCart() {
        return new AddToCartData();
    }

    private static AddToCartData.Product defaultProduct() {
        return new AddToCartData.Product();
    }

    /**
     * Builds the complete add-to-cart body captured in the browser request.
     */
    public static AddToCartData AddProductToCart(
            String userId,
            String productId,
            String productAddedBy,
            String productCategory,
            String productDescription,
            String productFor,
            String productImage,
            String productName,
            Integer productPrice,
            String productRating,
            Boolean productStatus,
            String productSubCategory,
            String productTotalOrders,
            Integer productVersion) {

        AddToCartData cartData = defaultCart();
        AddToCartData.Product product = defaultProduct();

        cartData.set_id(userId);

        product.set_id(productId);
        product.setProductAddedBy(productAddedBy);
        product.setProductCategory(productCategory);
        product.setProductDescription(productDescription);
        product.setProductFor(productFor);
        product.setProductImage(productImage);
        product.setProductName(productName);
        product.setProductPrice(productPrice);
        product.setProductRating(productRating);
        product.setProductStatus(productStatus);
        product.setProductSubCategory(productSubCategory);
        product.setProductTotalOrders(productTotalOrders);
        product.set__v(productVersion);

        cartData.setProduct(product);
        return cartData;
    }
}
