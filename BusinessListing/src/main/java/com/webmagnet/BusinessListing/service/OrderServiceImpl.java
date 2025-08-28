//package com.webmagnet.BusinessListing.service;
//
//import com.webmagnet.BusinessListing.domain.OrderStatus;
//import com.webmagnet.BusinessListing.domain.PaymentStatus;
//import com.webmagnet.BusinessListing.model.*;
//import com.webmagnet.BusinessListing.repository.AddressRepository;
//import com.webmagnet.BusinessListing.repository.OrderItemRepository;
//import com.webmagnet.BusinessListing.repository.OrderRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//
//public class OrderServiceImpl implements OrderService{
//    private final OrderRepository orderRepository;
//    private  final AddressRepository addressRepository;
//    private final OrderItemRepository orderItemRepository;
//    @Override
//    public Set<Order> createOrder(User user, Address shipnhAddress, Cart cart) {
//        if(!user.getAddresses().contains(shipnhAddress)){
//            user.getAddresses().add(shipnhAddress);
//        }
//        Address address=addressRepository.save(shipnhAddress);
//        Map<Long,List<CartItem>> itemsBySeller=cart.getCartItems().stream().collect(Collectors.groupingBy(item -> item.getProduct().getSeller().getId()));
//        List<Order> Orders=new HashSet<>();
//
//        for (Map.Entry<Long ,List<CartItem>> entry :itemsBySeller.entrySet()){
//            Long sellerId=entry.getKey();
//            List<CartItem> items=entry.getValue();
//            int totalOrderPrice=items.stream().mapToInt(CartItem::getSellingPrice).sum();
//            int totalItem=items.stream().mapToInt(CartItem::getQuantity).sum();
//
//            Order createOrder=new Order();
//            createOrder.setUser(user);
//            createOrder.setSellerId(sellerId);
//            createOrder.setTotalMrpPrice(totalOrderPrice);
//            createOrder.setTotalSellingPrice(totalOrderPrice);
//            createOrder.setShippingAddress(address);
//            createOrder.setTotalItem(totalItem);
//            createOrder.setOrderStatus(OrderStatus.PENDING);
//            createOrder.getPaymentDetails().setStatus(PaymentStatus.PENDING);
//            Order saveOrder=orderRepository.save(createOrder);
//            Orders.add(saveOrder);
//
//            List<OrderItem> orderItem=new ArrayList<>();
//            for (CartItem item:items){
//                OrderItem orderItem=new OrderItem();
//                orderItem.setOrder(saveOrder);
//                orderItem.setMrpPrice(item.getMrpPrice());
//                orderItem.setProduct(item.getProduct());
//                orderItem.setQuantity(item.getQuantity());
//                orderItem.setSize(item.getSize());
//                orderItem.getUserId(item.getUserId);
//                saveOrder.getOrderItems().add(orderItem);
//                OrderItem saveOrderItem=orderRepository.save(orderItem);
//            }
//
//        }
//        return Set.of();
//    }
//
//    @Override
//    public Order findOrderById(Long id) {
//        return null;
//    }
//
//    @Override
//    public List<Order> userOrderHistory(Long userId) {
//        return List.of();
//    }
//
//    @Override
//    public List<Order> sellerOrder(Long sellerId) {
//        return List.of();
//    }
//
//    @Override
//    public Order updateOrderStatus(Long orderId, OrderStatus orderStatus) {
//        return null;
//    }
//
//    @Override
//    public Order cancleOrder(Long orderId, User user) {
//        return null;
//    }
//}
