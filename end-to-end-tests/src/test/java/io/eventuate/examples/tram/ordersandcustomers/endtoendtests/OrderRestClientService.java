package io.eventuate.examples.tram.ordersandcustomers.endtoendtests;


import io.eventuate.examples.tram.ordersandcustomers.orders.webapi.CreateOrderRequest;
import io.eventuate.examples.tram.ordersandcustomers.orders.webapi.CreateOrderResponse;
import io.eventuate.examples.tram.ordersandcustomers.orders.webapi.GetOrderResponse;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/orders")
@RegisterRestClient(configKey="order-api")
public interface OrderRestClientService {
  @POST
  CreateOrderResponse createOrder(CreateOrderRequest createOrderRequest);
}
