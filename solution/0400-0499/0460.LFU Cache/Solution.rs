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
//
// 【语言实现说明】
// Rust 版本使用 Option<Rc<RefCell<Node>>> 管理双向链表节点，未额外设置哑节点（头尾哨兵），而是通过模式匹配处理边界情况。
// ============================================================================

use std::cell::RefCell;
use std::collections::HashMap;
use std::rc::Rc;

struct Node {
    key: i32,
    value: i32,
    freq: i32,
    prev: Option<Rc<RefCell<Node>>>,
    next: Option<Rc<RefCell<Node>>>,
}

impl Node {
    fn new(key: i32, value: i32) -> Self {
        Self {
            key,
            value,
            freq: 1,
            prev: None,
            next: None,
        }
    }
}

struct LinkedList {
    head: Option<Rc<RefCell<Node>>>,
    tail: Option<Rc<RefCell<Node>>>,
}

impl LinkedList {
    fn new() -> Self {
        Self {
            head: None,
            tail: None,
        }
    }

    fn push_front(&mut self, node: &Rc<RefCell<Node>>) {
        match self.head.take() {
            Some(head) => {
                head.borrow_mut().prev = Some(Rc::clone(node));
                node.borrow_mut().prev = None;
                node.borrow_mut().next = Some(head);
                self.head = Some(Rc::clone(node));
            }
            None => {
                node.borrow_mut().prev = None;
                node.borrow_mut().next = None;
                self.head = Some(Rc::clone(node));
                self.tail = Some(Rc::clone(node));
            }
        };
    }

    fn remove(&mut self, node: &Rc<RefCell<Node>>) {
        match (node.borrow().prev.as_ref(), node.borrow().next.as_ref()) {
            (None, None) => {
                self.head = None;
                self.tail = None;
            }
            (None, Some(next)) => {
                self.head = Some(Rc::clone(next));
                next.borrow_mut().prev = None;
            }
            (Some(prev), None) => {
                self.tail = Some(Rc::clone(prev));
                prev.borrow_mut().next = None;
            }
            (Some(prev), Some(next)) => {
                next.borrow_mut().prev = Some(Rc::clone(prev));
                prev.borrow_mut().next = Some(Rc::clone(next));
            }
        };
    }

    fn pop_back(&mut self) -> Option<Rc<RefCell<Node>>> {
        match self.tail.take() {
            Some(tail) => {
                self.remove(&tail);
                Some(tail)
            }
            None => None,
        }
    }

    fn is_empty(&self) -> bool {
        self.head.is_none()
    }
}

struct LFUCache {
    cache: HashMap<i32, Rc<RefCell<Node>>>,
    freq_map: HashMap<i32, LinkedList>,
    min_freq: i32,
    capacity: usize,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl LFUCache {
    fn new(capacity: i32) -> Self {
        Self {
            cache: HashMap::new(),
            freq_map: HashMap::new(),
            min_freq: 0,
            capacity: capacity as usize,
        }
    }

    fn get(&mut self, key: i32) -> i32 {
        if self.capacity == 0 {
            return -1;
        }

        match self.cache.get(&key) {
            Some(node) => {
                // 命中缓存时克隆 Rc 引用，提升节点频率并返回内部值
                let node = Rc::clone(node);
                self.incr_freq(&node);
                let value = node.borrow().value;
                value
            }
            None => -1,
        }
    }

    fn put(&mut self, key: i32, value: i32) {
        if self.capacity == 0 {
            return;
        }

        match self.cache.get(&key) {
            Some(node) => {
                let node = Rc::clone(node);
                node.borrow_mut().value = value;
                self.incr_freq(&node);
            }
            None => {
                // 容量已满时从 min_freq 链表尾部弹出最久未用节点并从 cache 移除
                if self.cache.len() == self.capacity {
                    let list = self.freq_map.get_mut(&self.min_freq).unwrap();
                    self.cache.remove(&list.pop_back().unwrap().borrow().key);
                }
                let node = Rc::new(RefCell::new(Node::new(key, value)));
                self.add_node(&node);
                self.cache.insert(key, node);
                self.min_freq = 1;
            }
        };
    }

    fn incr_freq(&mut self, node: &Rc<RefCell<Node>>) {
        let freq = node.borrow().freq;
        let list = self.freq_map.get_mut(&freq).unwrap();
        list.remove(node);
        // 若原频率链表变空则移除桶，且当 freq == min_freq 时递增 min_freq
        if list.is_empty() {
            self.freq_map.remove(&freq);
            if freq == self.min_freq {
                self.min_freq += 1;
            }
        }
        node.borrow_mut().freq += 1;
        self.add_node(node);
    }

    fn add_node(&mut self, node: &Rc<RefCell<Node>>) {
        let freq = node.borrow().freq;
        match self.freq_map.get_mut(&freq) {
            Some(list) => {
                list.push_front(node);
            }
            None => {
                let mut list = LinkedList::new();
                list.push_front(node);
                self.freq_map.insert(node.borrow().freq, list);
            }
        };
    }
}
