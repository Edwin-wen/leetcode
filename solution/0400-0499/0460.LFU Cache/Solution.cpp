// clang-format off
// ============================================================================
// 460. LFU 缓存 - 方法一：双哈希表 + 双向链表
//
// 【算法思路】
// 为实现 O(1) 的 get 与 put，需要同时追踪每个键的「访问频率」以及「同频率下的最近使用顺序」：
// 1) 键哈希表 map：保存 key 到节点 Node 的映射，支持 O(1) 定位节点；
// 2) 频率哈希表 freqMap：保存频率 freq 到双向链表的映射，同一频率的节点按最近使用时间排列（新用节点插在链表头，最久未用节点在链表尾）；
// 3) 最小频率变量 minFreq：随时记录当前缓存中的最低频率。当缓存满需淘汰时，直接从 freqMap[minFreq] 链表尾部移除节点；每次访问或更新节点时将其从原频率链表摘除并移入 freq + 1 链表头部，若原链表变空且原频率恰好等于 minFreq，则递增 minFreq；插入全新键时将 minFreq 重置为 1。
//
// 【图示推演】
// 以 capacity = 2 为例：
// put(1,1): minFreq=1, freqMap[1]: [1(v=1)]
// put(2,2): minFreq=1, freqMap[1]: [2(v=2) <-> 1(v=1)]
// get(1)  : 1 移至 freq=2, minFreq 仍为 1, freqMap[1]: [2], freqMap[2]: [1]
// put(3,3): 容量满，淘汰 minFreq=1 链尾的键 2；插入 3 到 freqMap[1]，minFreq=1。
//
// 【复杂度分析】
// 时间复杂度：O(1)，get 和 put 仅涉及哈希表查询及双向链表头尾/指定节点的常数时间指针修改。
// 空间复杂度：O(capacity)，哈希表与双向链表中最多同时保存 capacity 个节点。
// ============================================================================
// clang-format on

class Node {
public:
    int key;
    int value;
    int freq;
    Node* prev;
    Node* next;
    Node(int key, int value) {
        this->key = key;
        this->value = value;
        this->freq = 1;
        this->prev = nullptr;
        this->next = nullptr;
    }
};

class DoublyLinkedList {
public:
    Node* head;
    Node* tail;
    DoublyLinkedList() {
        this->head = new Node(-1, -1);
        this->tail = new Node(-1, -1);
        this->head->next = this->tail;
        this->tail->prev = this->head;
    }
    void addFirst(Node* node) {
        node->prev = this->head;
        node->next = this->head->next;
        this->head->next->prev = node;
        this->head->next = node;
    }
    Node* remove(Node* node) {
        node->next->prev = node->prev;
        node->prev->next = node->next;
        node->next = nullptr;
        node->prev = nullptr;
        return node;
    }
    Node* removeLast() {
        return remove(this->tail->prev);
    }
    bool isEmpty() {
        return this->head->next == this->tail;
    }
};

class LFUCache {
public:
    LFUCache(int capacity) {
        this->capacity = capacity;
        this->minFreq = 0;
    }

    int get(int key) {
        if (capacity == 0 || map.find(key) == map.end()) {
            return -1;
        }
        // 键存在时通过 map 定位节点，递增其频率后返回对应值
        Node* node = map[key];
        incrFreq(node);
        return node->value;
    }

    void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        if (map.find(key) != map.end()) {
            Node* node = map[key];
            node->value = value;
            incrFreq(node);
            return;
        }
        // 缓存已满时从最小频率链表尾部淘汰最久未使用的节点
        if (map.size() == capacity) {
            DoublyLinkedList* list = freqMap[minFreq];
            Node* node = list->removeLast();
            map.erase(node->key);
        }
        Node* node = new Node(key, value);
        addNode(node);
        map[key] = node;
        minFreq = 1;
    }

private:
    int capacity;
    int minFreq;
    unordered_map<int, Node*> map;
    unordered_map<int, DoublyLinkedList*> freqMap;

    void incrFreq(Node* node) {
        int freq = node->freq;
        DoublyLinkedList* list = freqMap[freq];
        list->remove(node);
        // 若旧频率链表为空则清理该频率桶，并在必要时同步递增 minFreq
        if (list->isEmpty()) {
            freqMap.erase(freq);
            if (freq == minFreq) {
                minFreq++;
            }
        }
        node->freq++;
        addNode(node);
    }

    void addNode(Node* node) {
        int freq = node->freq;
        if (freqMap.find(freq) == freqMap.end()) {
            freqMap[freq] = new DoublyLinkedList();
        }
        DoublyLinkedList* list = freqMap[freq];
        list->addFirst(node);
        freqMap[freq] = list;
    }
};

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache* obj = new LFUCache(capacity);
 * int param_1 = obj->get(key);
 * obj->put(key,value);
 */