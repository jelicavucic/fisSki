#include "Node.h"

class LocationNode : public Node
{
private:
    std::string name;
public:
    LocationNode(const std::string &id, const std::string &name) : Node(id), name(name) {};
    
    std::string getName() const
    {
        return this->name;
    }

    void setName(const std::string &name)
    {
        this->name = name;
    }
    
    std::string serialize() const override
    {
        return "LocationNode" + id + " " + name + "\n";
    }

    void deserialize(std::istringstream &iss) override
    {
        iss >> name;
    }
};