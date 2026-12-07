// ============================================================================
// 23. 合并 K 个升序链表 - 方法一：优先队列（小根堆）
//
// 【题目描述】
// 给你一个链表数组，每个链表都已经按升序排列。
//
// 请你将所有链表合并到一个升序链表中，返回合并后的链表。
//
// 示例 1：
//
// 输入：lists = [[1,4,5],[1,3,4],[2,6]]
// 输出：[1,1,2,3,4,4,5,6]
// 解释：链表数组如下：
// [
// 1->4->5,
// 1->3->4,
// 2->6
// ]
// 将它们合并到一个有序链表中得到。
// 1->1->2->3->4->4->5->6
//
// 示例 2：
//
// 输入：lists = []
// 输出：[]
//
// 示例 3：
//
// 输入：lists = [[]]
// 输出：[]
//
// 提示：
//
// - k == lists.length
//
// - 0 <= k <= 10^4
//
// - 0 <= lists[i].length <= 500
//
// - -10^4 <= lists[i][j] <= 10^4
//
// - lists[i] 按 升序 排列
//
// - lists[i].length 的总和不超过 10^4
//
// 【算法思路】
// 任意时刻，合并结果链表的下一个节点只可能是当前尚未耗尽的各条链表头节点之一。
// 使用小根堆维护至多 k 个候选头节点，初始将所有非空链表的头节点入堆。
// 每次从堆顶弹出值最小的节点接到结果链表尾部，若该节点存在后继则将其后继入堆，直到堆为空。
//
// 【图示推演】
// lists = [[1,4,5], [1,3,4], [2,6]]
//   初始入堆: pq = {1(表0), 1(表1), 2(表2)}
//   pop 1(表0) -> 接入结果[1],   入堆 4 -> pq = {1(表1), 2, 4}
//   pop 1(表1) -> 接入结果[1,1], 入堆 3 -> pq = {2, 3, 4}
//   pop 2(表2) -> 接入结果[1,1,2], 入堆 6 -> pq = {3, 4, 6} ...
//   最终串成完整升序链表: 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为所有链表节点总数，k 为链表条数，每个节点进出堆各一次。
// 空间复杂度：O(k)，小根堆中同时至多保存 k 条链表的当前头节点。
//
// 【语言实现说明】
// PHP 版本未依赖内置堆类，而是用数组手写小根堆（heapify、siftUp、siftDown）来维护各链表当前最小节点。
// ============================================================================

# Definition for singly-linked list.
class ListNode {
    public $val;
    public $next;
    public function __construct($val = 0, $next = null) {
        $this->val = $val;
        $this->next = $next;
    }
}

class Solution {
    /**
     * @param ListNode[] $lists
     * @return ListNode
     */

    function mergeKLists($lists) {
        $pq = [];
        if ($lists != null) {
            foreach ($lists as $head) {
                if ($head != null) {
                    $pq[] = $head;
                }
            }
        }
        // 自底向上将初始非空头节点数组调整为小根堆
        $this->heapify($pq);
        $dummy = new ListNode();
        $cur = $dummy;
        while (count($pq) > 0) {
            // 弹出堆顶最小节点并接到结果链表尾部
            $node = $this->heappop($pq);
            // 将刚弹出节点的后继插入堆中并上浮调整
            if ($node->next != null) {
                $this->heappush($pq, $node->next);
            }
            $cur->next = $node;
            $cur = $node;
        }
        return $dummy->next;
    }

    // 从最后一个非叶子节点开始执行下沉建堆
    function heapify(&$pq) {
        for ($i = intdiv(count($pq), 2) - 1; $i >= 0; $i--) {
            $this->siftDown($pq, $i);
        }
    }

    function heappush(&$pq, $node) {
        $pq[] = $node;
        $this->siftUp($pq, count($pq) - 1);
    }

    function heappop(&$pq) {
        $top = $pq[0];
        $last = array_pop($pq);
        if (count($pq) > 0) {
            $pq[0] = $last;
            $this->siftDown($pq, 0);
        }
        return $top;
    }

    function siftUp(&$pq, $i) {
        while ($i > 0) {
            $p = intdiv($i - 1, 2);
            if ($pq[$p]->val <= $pq[$i]->val) {
                break;
            }
            [$pq[$p], $pq[$i]] = [$pq[$i], $pq[$p]];
            $i = $p;
        }
    }

    // 向下调整堆结构，保证父节点值始终不大于左右子节点
    function siftDown(&$pq, $i) {
        $n = count($pq);
        while (true) {
            $s = $i;
            $l = $i * 2 + 1;
            $r = $l + 1;
            if ($l < $n && $pq[$l]->val < $pq[$s]->val) {
                $s = $l;
            }
            if ($r < $n && $pq[$r]->val < $pq[$s]->val) {
                $s = $r;
            }
            if ($s == $i) {
                break;
            }
            [$pq[$s], $pq[$i]] = [$pq[$i], $pq[$s]];
            $i = $s;
        }
    }
}
