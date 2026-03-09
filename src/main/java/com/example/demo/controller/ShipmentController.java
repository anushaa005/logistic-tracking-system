package com.example.demo.controller;

import com.example.demo.model.Shipment;
import com.example.demo.model.ShipmentEvent;
import com.example.demo.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


    @RestController
    @RequestMapping("/shipments")
    public class ShipmentController {

        @Autowired
        ShipmentService service;

        @PostMapping
        public Shipment createShipment(@RequestBody Shipment shipment){
            return service.createShipment(shipment);
        }

        @PutMapping("/{id}/location")
        public Shipment updateLocation(@PathVariable Long id,
                                       @RequestParam String location){
            return service.updateLocation(id, location);
        }

        @GetMapping("/{id}/tracking")
        public List<ShipmentEvent> trackShipment(@PathVariable Long id){
            return service.getTrackingHistory(id);
        }
    }

