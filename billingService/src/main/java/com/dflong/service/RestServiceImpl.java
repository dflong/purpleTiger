package com.dflong.service;

import com.dflong.RestService;
import org.apache.dubbo.config.annotation.Service;
import org.springframework.stereotype.Component;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * ### billingService Dubbo的rest协议
 * GET http://localhost:8082/api/sayHello
 */
@Service(protocol = {"rest", "dubbo"}) // 取application.properties的配置
@Component("restService")
@Path("api")
@Consumes({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
@Produces({MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN})
public class RestServiceImpl implements RestService {

    @GET
    @Path("sayHello")
    @Override
    public String sayHello() {
        return "hi hi hi hi hi hi hi hi hi hi hi";
    }
}
