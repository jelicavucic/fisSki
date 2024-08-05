#include "Node.h"
#include <unordered_map>
#include <sstream>

class IntersectionNode : public Node
{
private:
    int maxVehicles;
    std::unordered_map<std::string, double> transitionLengths; 
    std::unordered_map<std::string, double> averageSpeeds;

public: 
    IntersectionNode(const std::string &id, int maxVehicles) : id(id), maxVehicles(maxVehicles) {}

    int getMaxVehicles() const
    {
        return this->maxVehicles;
    }

    void setMaxVehicles(int maxVehicles)
    {
        this->maxVehicles = maxVehicles;
    }
    void addTransition(const std::string& fromNodeID, const std::string& toNodeID, double length, double speed) //dodaje prelaz izmedju dva cvora puta
    {
        transitionLengths[fromNodeID + "_" + toNodeID] = length;
        averageSpeeds[fromNodeID + "_" + toNodeID] = speed;
    }

    bool canTransition(const std::string& fromNodeID, const std::string& toNodeID) const // da li postoji prelaz izmedju dva puta
    {
        return transitionLengths.find(fromNodeID + "_" + toNodeID) != transitionLengths.end();
    }

    double getTransitionLength(const std::string& fromNodeID, const std::string& toNodeID) const // duzina prelaza izmedju dva puta
    {
        return transitionLengths.at(fromNodeID + "_" + toNodeID);
    }

    double getAverageSpeed(const std::string& fromNodeID, const std::string& toNodeID) const  //prosjecna brzina izmedju dva cvora puta
    {
        return averageSpeeds.at(fromNodeID + "_" + toNodeID);
    }

    std::string serialize() const override
    {
        std::ostringstream oss;
        oss << "IntersectionNode " << id;
        for(const auto& pair : transitionLengths)
        {
            oss << " " << pair.first << " " << pair.second << " " << averageSpeed.at(pair.first);
        }
        return oss.str();
    }

    static IntersectionNode* deserializde(const std::string &data)
    {
        std::istringstream iss(data);
        std::string nodeTopy, id;
        iss >> nodeType >> id;
        IntersectionNode* node  = new IntersectionNode(id);

        std::string fromTo;
        double length, speed;
        while(iss >> fromTo >> length >> speed)
        {
            size_t pos = fromTo.find("_");
            std::string fromNodeID = fromTo.substr(0, pos);
            std::string toNodeID = fromTo.substr(pos + 1);
            node->addTransition(fromNodeID, toNodeID, length, speed);
        }

        return node;
    }
};