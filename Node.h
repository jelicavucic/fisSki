#pragma once
#include <string>

class Node
{
public:
    std::string id;

    Node(const st::string &id) : id(id) {}

    virtual ~Node() {};
    virtual std::string serialize() const = 0;
    virtual void deserialize(std::istringstream &iss) = 0;

};