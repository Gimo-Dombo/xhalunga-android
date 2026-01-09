/*
package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.dombo.xhalungaapp.models.OrderItem;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final String CART_PREFS = "cart_preferences";
    private static final String CART_ITEMS_KEY = "cart_items";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public CartManager(Context context) {
        sharedPreferences = context.getSharedPreferences(CART_PREFS, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addToCart(OrderItem item) {
        List<OrderItem> cartItems = getCartItems();
        cartItems.add(item);
        saveCartItems(cartItems);
    }

    public void removeFromCart(int position) {
        List<OrderItem> cartItems = getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
            saveCartItems(cartItems);
        }
    }

    public void updateCartItem(int position, OrderItem updatedItem) {
        List<OrderItem> cartItems = getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            cartItems.set(position, updatedItem);
            saveCartItems(cartItems);
        }
    }

    public List<OrderItem> getCartItems() {
        String json = sharedPreferences.getString(CART_ITEMS_KEY, "");
        if (json.isEmpty()) {
            return new ArrayList<>();
        }

        Type type = new TypeToken<List<OrderItem>>() {}.getType();
        List<OrderItem> items = gson.fromJson(json, type);
        return items != null ? items : new ArrayList<>();
    }

    public void clearCart() {
        sharedPreferences.edit().remove(CART_ITEMS_KEY).apply();
    }

    public double getCartTotal() {
        List<OrderItem> cartItems = getCartItems();
        double total = 0.0;
        for (OrderItem item : cartItems) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getCartItemCount() {
        return getCartItems().size();
    }

    private void saveCartItems(List<OrderItem> cartItems) {
        String json = gson.toJson(cartItems);
        sharedPreferences.edit().putString(CART_ITEMS_KEY, json).apply();
    }

    public boolean hasItems() {
        return !getCartItems().isEmpty();
    }
}





package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.dombo.xhalungaapp.models.OrderItem;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final String CART_PREFS = "cart_preferences";
    private static final String CART_ITEMS_KEY = "cart_items";
    private static final String RESTAURANT_ID_KEY = "current_restaurant_id";
    private static final String RESTAURANT_NAME_KEY = "current_restaurant_name";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public CartManager(Context context) {
        sharedPreferences = context.getSharedPreferences(CART_PREFS, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addToCart(OrderItem item) {
        List<OrderItem> cartItems = getCartItems();

        // Verificar se o item já existe no carrinho
        boolean itemExists = false;
        for (int i = 0; i < cartItems.size(); i++) {
            OrderItem existingItem = cartItems.get(i);
            if (existingItem.getProductId().equals(item.getProductId())) {
                // Atualizar quantidade
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                cartItems.set(i, existingItem);
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            cartItems.add(item);
        }

        saveCartItems(cartItems);
    }

    public boolean addItemToCart(String productId, String productName, double price,
                                 int quantity, String restaurantId, String restaurantName) {
        try {
            // Verificar se estamos no mesmo restaurante
            String currentRestaurantId = getCurrentRestaurantId();
            if (currentRestaurantId != null && !currentRestaurantId.equals(restaurantId)) {
                // Restaurante diferente, limpar carrinho
                clearCart();
            }

            // Definir restaurante atual
            setCurrentRestaurant(restaurantId, restaurantName);

            OrderItem item = new OrderItem();
            item.setProductId(productId);
            item.setProductName(productName);
            item.setPrice(price);
            item.setQuantity(quantity);
            item.setSubtotal(price * quantity);

            addToCart(item);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void removeFromCart(int position) {
        List<OrderItem> cartItems = getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
            saveCartItems(cartItems);

            // Se o carrinho estiver vazio, limpar restaurante atual
            if (cartItems.isEmpty()) {
                clearCurrentRestaurant();
            }
        }
    }

    public void removeFromCart(String productId) {
        List<OrderItem> cartItems = getCartItems();
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getProductId().equals(productId)) {
                cartItems.remove(i);
                saveCartItems(cartItems);

                // Se o carrinho estiver vazio, limpar restaurante atual
                if (cartItems.isEmpty()) {
                    clearCurrentRestaurant();
                }
                break;
            }
        }
    }

    public void updateCartItem(int position, OrderItem updatedItem) {
        List<OrderItem> cartItems = getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            cartItems.set(position, updatedItem);
            saveCartItems(cartItems);
        }
    }

    public void updateItemQuantity(String productId, int newQuantity) {
        List<OrderItem> cartItems = getCartItems();
        for (int i = 0; i < cartItems.size(); i++) {
            OrderItem item = cartItems.get(i);
            if (item.getProductId().equals(productId)) {
                if (newQuantity <= 0) {
                    cartItems.remove(i);
                } else {
                    item.setQuantity(newQuantity);
                    item.setSubtotal(item.getPrice() * newQuantity);
                    cartItems.set(i, item);
                }
                saveCartItems(cartItems);

                // Se o carrinho estiver vazio, limpar restaurante atual
                if (cartItems.isEmpty()) {
                    clearCurrentRestaurant();
                }
                break;
            }
        }
    }

    public List<OrderItem> getCartItems() {
        String json = sharedPreferences.getString(CART_ITEMS_KEY, "");
        if (json.isEmpty()) {
            return new ArrayList<>();
        }

        try {
            Type type = new TypeToken<List<OrderItem>>() {}.getType();
            List<OrderItem> items = gson.fromJson(json, type);
            return items != null ? items : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void clearCart() {
        sharedPreferences.edit()
                .remove(CART_ITEMS_KEY)
                .remove(RESTAURANT_ID_KEY)
                .remove(RESTAURANT_NAME_KEY)
                .apply();
    }

    public double getCartTotal() {
        List<OrderItem> cartItems = getCartItems();
        double total = 0.0;
        for (OrderItem item : cartItems) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getItemCount() {
        return getCartItems().size();
    }

    public int getItemCount(String productId) {
        List<OrderItem> cartItems = getCartItems();
        for (OrderItem item : cartItems) {
            if (item.getProductId().equals(productId)) {
                return item.getQuantity();
            }
        }
        return 0;
    }

    public String getCurrentRestaurantId() {
        return sharedPreferences.getString(RESTAURANT_ID_KEY, null);
    }

    public String getCurrentRestaurantName() {
        return sharedPreferences.getString(RESTAURANT_NAME_KEY, null);
    }

    private void setCurrentRestaurant(String restaurantId, String restaurantName) {
        sharedPreferences.edit()
                .putString(RESTAURANT_ID_KEY, restaurantId)
                .putString(RESTAURANT_NAME_KEY, restaurantName)
                .apply();
    }

    private void clearCurrentRestaurant() {
        sharedPreferences.edit()
                .remove(RESTAURANT_ID_KEY)
                .remove(RESTAURANT_NAME_KEY)
                .apply();
    }

    private void saveCartItems(List<OrderItem> cartItems) {
        String json = gson.toJson(cartItems);
        sharedPreferences.edit().putString(CART_ITEMS_KEY, json).apply();
    }

    public boolean hasItems() {
        return !getCartItems().isEmpty();
    }

    public boolean isFromSameRestaurant(String restaurantId) {
        String currentRestaurantId = getCurrentRestaurantId();
        return currentRestaurantId != null && currentRestaurantId.equals(restaurantId);
    }
}


 */


package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.dombo.xhalungaapp.models.OrderItem;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final String CART_PREFS = "cart_preferences";
    private static final String CART_ITEMS_KEY = "cart_items";
    private static final String RESTAURANT_ID_KEY = "current_restaurant_id";
    private static final String RESTAURANT_NAME_KEY = "current_restaurant_name";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public CartManager(Context context) {
        sharedPreferences = context.getSharedPreferences(CART_PREFS, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addToCart(OrderItem item) {
        List<OrderItem> cartItems = getCartItems();

        // Verificar se o item já existe no carrinho
        boolean itemExists = false;
        for (int i = 0; i < cartItems.size(); i++) {
            OrderItem existingItem = cartItems.get(i);
            if (existingItem.getMenuItemId().equals(item.getMenuItemId())) {
                // Atualizar quantidade
                existingItem.setQuantidade(existingItem.getQuantidade() + item.getQuantidade());
                cartItems.set(i, existingItem);
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            cartItems.add(item);
        }

        saveCartItems(cartItems);
    }

    public boolean addItemToCart(String productId, String productName, double price,
                                 int quantity, String restaurantId, String restaurantName) {
        try {
            // Verificar se estamos no mesmo restaurante
            String currentRestaurantId = getCurrentRestaurantId();
            if (currentRestaurantId != null && !currentRestaurantId.equals(restaurantId)) {
                // Restaurante diferente, limpar carrinho
                clearCart();
            }

            // Definir restaurante atual
            setCurrentRestaurant(restaurantId, restaurantName);

            OrderItem item = new OrderItem();
            item.setMenuItemId(productId);
            item.setNomeItem(productName);
            item.setPrecoUnitario(price);
            item.setQuantidade(quantity);
            item.setSubtotal(price * quantity);

            addToCart(item);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void removeFromCart(int position) {
        List<OrderItem> cartItems = getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
            saveCartItems(cartItems);

            // Se o carrinho estiver vazio, limpar restaurante atual
            if (cartItems.isEmpty()) {
                clearCurrentRestaurant();
            }
        }
    }

    public void removeFromCart(String productId) {
        List<OrderItem> cartItems = getCartItems();
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getMenuItemId().equals(productId)) {
                cartItems.remove(i);
                saveCartItems(cartItems);

                // Se o carrinho estiver vazio, limpar restaurante atual
                if (cartItems.isEmpty()) {
                    clearCurrentRestaurant();
                }
                break;
            }
        }
    }

    public void updateCartItem(int position, OrderItem updatedItem) {
        List<OrderItem> cartItems = getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            cartItems.set(position, updatedItem);
            saveCartItems(cartItems);
        }
    }

    public void updateItemQuantity(String productId, int newQuantity) {
        List<OrderItem> cartItems = getCartItems();
        for (int i = 0; i < cartItems.size(); i++) {
            OrderItem item = cartItems.get(i);
            if (item.getMenuItemId().equals(productId)) {
                if (newQuantity <= 0) {
                    cartItems.remove(i);
                } else {
                    item.setQuantidade(newQuantity);
                    item.setSubtotal(item.getPrecoUnitario() * newQuantity);
                    cartItems.set(i, item);
                }
                saveCartItems(cartItems);

                // Se o carrinho estiver vazio, limpar restaurante atual
                if (cartItems.isEmpty()) {
                    clearCurrentRestaurant();
                }
                break;
            }
        }
    }

    public List<OrderItem> getCartItems() {
        String json = sharedPreferences.getString(CART_ITEMS_KEY, "");
        if (json.isEmpty()) {
            return new ArrayList<>();
        }

        try {
            Type type = new TypeToken<List<OrderItem>>() {}.getType();
            List<OrderItem> items = gson.fromJson(json, type);
            return items != null ? items : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void clearCart() {
        sharedPreferences.edit()
                .remove(CART_ITEMS_KEY)
                .remove(RESTAURANT_ID_KEY)
                .remove(RESTAURANT_NAME_KEY)
                .apply();
    }

    public double getCartTotal() {
        List<OrderItem> cartItems = getCartItems();
        double total = 0.0;
        for (OrderItem item : cartItems) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getItemCount() {
        return getCartItems().size();
    }

    public int getTotalItemCount() {
        List<OrderItem> cartItems = getCartItems();
        int total = 0;
        for (OrderItem item : cartItems) {
            total += item.getQuantidade();
        }
        return total;
    }

    public int getItemQuantity(String productId) {
        List<OrderItem> cartItems = getCartItems();
        for (OrderItem item : cartItems) {
            if (item.getMenuItemId().equals(productId)) {
                return item.getQuantidade();
            }
        }
        return 0;
    }

    public String getCurrentRestaurantId() {
        return sharedPreferences.getString(RESTAURANT_ID_KEY, null);
    }

    public String getCurrentRestaurantName() {
        return sharedPreferences.getString(RESTAURANT_NAME_KEY, null);
    }

    private void setCurrentRestaurant(String restaurantId, String restaurantName) {
        sharedPreferences.edit()
                .putString(RESTAURANT_ID_KEY, restaurantId)
                .putString(RESTAURANT_NAME_KEY, restaurantName)
                .apply();
    }

    private void clearCurrentRestaurant() {
        sharedPreferences.edit()
                .remove(RESTAURANT_ID_KEY)
                .remove(RESTAURANT_NAME_KEY)
                .apply();
    }

    private void saveCartItems(List<OrderItem> cartItems) {
        String json = gson.toJson(cartItems);
        sharedPreferences.edit().putString(CART_ITEMS_KEY, json).apply();
    }

    public boolean hasItems() {
        return !getCartItems().isEmpty();
    }

    public boolean isFromSameRestaurant(String restaurantId) {
        String currentRestaurantId = getCurrentRestaurantId();
        return currentRestaurantId != null && currentRestaurantId.equals(restaurantId);
    }

    // Método para obter um item específico do carrinho
    public OrderItem getCartItem(String productId) {
        List<OrderItem> cartItems = getCartItems();
        for (OrderItem item : cartItems) {
            if (item.getMenuItemId().equals(productId)) {
                return item;
            }
        }
        return null;
    }

    // Método para verificar se um produto já está no carrinho
    public boolean isItemInCart(String productId) {
        return getCartItem(productId) != null;
    }
}