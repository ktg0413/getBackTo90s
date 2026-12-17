# Single Linked List

I'm struggling with accessing struct in the class.

```c++
private:
	struct Node{ // in c++, doesn't need typedef for struct
		int data;
		Node* next; // pointing next node
	};
	
	// to use Node struct, need to instant like: Node node;
	// and then we can access data in struct with node.data;
	
	Node node; // initiate node here.

public:
	SLL(int a){
		// ...
	} 

	void append(Node head, Node* add){ 
		// ...
	}

```

I think the JAVA that I learned form college affect my thinking a lot.

