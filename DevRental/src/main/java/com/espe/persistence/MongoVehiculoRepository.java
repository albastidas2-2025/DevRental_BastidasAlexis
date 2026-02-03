package com.espe.persistence;

import com.espe.repository.IVehiculoRepository;

import com.espe.model.Vehiculo;
import com.espe.repository.IVehiculoRepository;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoVehiculoRepository  implements IVehiculoRepository {
    private final MongoCollection<Document> collection;

    public MongoVehiculoRepository() {
        // Reemplaza con tu URI real de Atlas
        MongoClient mongoClient = MongoClients.create("mongodb+srv://user:pass@cluster.mongodb.net/");
        MongoDatabase database = mongoClient.getDatabase("DevRentalDB");
        this.collection = database.getCollection("vehiculos");
    }

    @Override
    public void guardar(Vehiculo v) {
        Document doc = new Document("placa", v.getPlaca())
                .append("marca", v.getMarca())
                .append("precio", v.getPrecio());
        collection.insertOne(doc);
    }
}
