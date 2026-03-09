package com.example.demo.service;

import com.example.demo.model.Shipment;
import com.example.demo.model.ShipmentEvent;
import com.example.demo.repository.ShipmentEventRepository;
import com.example.demo.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentService {

    @Autowired
    ShipmentRepository shipmentRepo;

    @Autowired
    ShipmentEventRepository eventRepo;

    public Shipment createShipment(Shipment shipment){

        shipment.setStatus("CREATED");
        Shipment saved = shipmentRepo.save(shipment);

        ShipmentEvent event = new ShipmentEvent();
        event.setShipmentId(saved.getShipmentId());
        event.setLocation(shipment.getOrigin());
        event.setStatus("CREATED");

        eventRepo.save(event);

        return saved;
    }

    public Shipment updateLocation(Long shipmentId, String location){

        Shipment shipment = shipmentRepo.findById(shipmentId).orElseThrow();

        shipment.setStatus("IN_TRANSIT");
        shipmentRepo.save(shipment);

        ShipmentEvent event = new ShipmentEvent();
        event.setShipmentId(shipmentId);
        event.setLocation(location);
        event.setStatus("IN_TRANSIT");

        eventRepo.save(event);

        return shipment;
    }

    public List<ShipmentEvent> getTrackingHistory(Long shipmentId){
        return eventRepo.findByShipmentId(shipmentId);
    }
}
