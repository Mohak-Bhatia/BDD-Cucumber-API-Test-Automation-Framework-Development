package propertiesFetcher;

public class FetchResources {
    
    public static String getBaseUri() {
        return System.getenv("BASE_URI");
    }
    
    public static String getLoginResource() {
    	return System.getenv("LOGIN_ENDPOINT");
    }
    
    public static String getFilterResource() {
    	return System.getenv("FILTER_ENDPOINT");
    }
    
    public static String getOrderHistoryResource() {
    	return System.getenv("ORDERHISTORY_ENDPOINT");
    }
    
    public static String getAddToCartResource() {
    	return System.getenv("ADD_TO_CART_ENDPOINT");
    }
    
    public static String getRemoveFromCartResource() {
    	return System.getenv("REMOVE_FROM_CART");
    }
    
    
    
    
   
    
    
    

}
