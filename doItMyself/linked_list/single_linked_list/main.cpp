#include "linked_list.hpp"
#include <iostream>
using namespace std;

int main() {
    SLL* node1 = new SLL(5);
    SLL* node2 = new SLL(3);
    SLL* node3 = new SLL(8);
    SLL* node4 = new SLL(1);
    SLL* node5 = new SLL(9);

    node1.append(node2);
    node1.append(node3);
    node1.append(node4);
    node1.append(node5);


}