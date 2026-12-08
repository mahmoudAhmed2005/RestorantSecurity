package com.restorant_springdemo.restorant.mapper;

import com.restorant_springdemo.restorant.dto.OrderDto;
import com.restorant_springdemo.restorant.model.Order;
import com.restorant_springdemo.restorant.model.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "٢٠٢٦-١٢-٠٦T١٧:٥٣:٢٢+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.2 (Eclipse Adoptium)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public Order toEntity(OrderDto orderDto) {
        if ( orderDto == null ) {
            return null;
        }

        Order order = new Order();

        order.setId( orderDto.getId() );
        order.setCode( orderDto.getCode() );
        order.setTotalPrice( orderDto.getTotalPrice() );
        order.setTotalNumber( orderDto.getTotalNumber() );

        return order;
    }

    @Override
    public OrderDto toDto(Order order) {
        if ( order == null ) {
            return null;
        }

        OrderDto orderDto = new OrderDto();

        orderDto.setUserId( orderUserId( order ) );
        orderDto.setProductIds( mapProductsToIds( order.getProducts() ) );
        orderDto.setId( order.getId() );
        orderDto.setCode( order.getCode() );
        orderDto.setTotalPrice( order.getTotalPrice() );
        orderDto.setTotalNumber( order.getTotalNumber() );

        return orderDto;
    }

    @Override
    public List<OrderDto> toDtoList(List<Order> orders) {
        if ( orders == null ) {
            return null;
        }

        List<OrderDto> list = new ArrayList<OrderDto>( orders.size() );
        for ( Order order : orders ) {
            list.add( toDto( order ) );
        }

        return list;
    }

    private Long orderUserId(Order order) {
        if ( order == null ) {
            return null;
        }
        User user = order.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
