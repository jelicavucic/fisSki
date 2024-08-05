#include "Node.h"
#include <sstream>

class RoadNode : public Node
{
private:
    double length;
    double maxSpeed;
    int maxVehicles;

public:
    RoadNode(const std::string &id, double length, double maxSpeed, int maxVehicles) : Node(id), length(length), maxSpeed(maxSpeed), maxVehicles(maxVehicles) {}
    
    double getLength() const
    {
        return this->length;
    }

    void setLength(double length)
    {
        this->length = length;
    }

    double getMaxSpeed() const
    {
        return this->maxSpeed;
    }

    void setMaxSpeed(double maxSpeed)
    {
        this->maxSpeed = maxSpeed;
    }

    int getMaxVehicles() const
    {
        return this->maxVehicles;
    }

    void setMaxVehicles(int maxVehicles)
    {
        this->maxVehicles = maxVehicles;
    }

    std::string serialize() const override
    {
        return "RoadNode" + id + " " + std::to_string(length) + " " + std::to_string(maxSpeed) + " " + std::to_string(maxVehicles);
    }

    static RoadNode* deserialize(const std::string &data)
    {
        std::istringstream iss(data.substr(21));
        std::string id;
        double length, maxSpeed;
        int maxVehicles;
        iss >> id >> length >> maxSpeed >> maxVehicles;
        return new RoadNode(id, length, maxSpeed, maxVehicles);
    }
};