package com.groupeisi.m2gl.web.endpoint;

import com.groupeisi.m2gl.GetSoldeRequest;
import com.groupeisi.m2gl.SoldeResponse;
import com.groupeisi.m2gl.service.BanqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class BanqueEndpoint {

    private static final String NAMESPACE_URI = "http://www.isi.com/banque";

    @Autowired
    private BanqueService banqueService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSoldeRequest")
    @ResponsePayload
    public SoldeResponse getSolde(@RequestPayload GetSoldeRequest request) {
        SoldeResponse response = new SoldeResponse();
        response.setSolde(banqueService.getSolde(request.getTel()));
        return response;
    }
}
