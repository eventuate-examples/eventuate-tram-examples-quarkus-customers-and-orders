package io.eventuate.examples.tram.ordersandcustomers.endtoendtests;

import io.eventuate.examples.tram.ordersandcustomers.orderhistory.common.CustomerView;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/customers")
@RegisterRestClient(configKey="customer-view-api")
public interface CustomerViewRestClientService {

  @Path("/{customerId}")
  @GET
  CustomerView getCustomer(@PathParam("customerId") Long customerId);
}
