I'm struggling with accessing struct in the class.

```c++
struct Node{ // in c++, don't need typedef
	int data;
	Node* next; // pointing next node
};

// to use Node struct, need to instant like: Node node;
// and then we can access data in struct with node.data;

SLL(int a){
	Node node; // because we initiate node here.
	// ...
} 
// we need to use node obj instead of pointer.
void append(Node head, Node* add){ 
	// ...
}

```