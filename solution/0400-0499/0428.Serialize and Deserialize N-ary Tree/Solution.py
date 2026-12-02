# ============================================================================
# 428. 序列化和反序列化 N 叉树 - 方法一：层序遍历 + 孩子结束哨兵
#
# 【算法思路】
# N 叉树每个节点的孩子数量不固定，直接输出层序值无法区分每个孩子归属于哪一个父节点。
# 序列化时先记录根节点值并入队；每当出队一个节点，将其所有孩子的值依次加入结果并入队，随后追加特殊分隔符「#」标记该节点的孩子列表到此结束，最终以逗号拼接。
# 反序列化时按逗号切分字符串，创建根节点入队；每当出队一个节点，连续读取后续元素构建子节点并入队，直到遇见「#」才切换到队列中的下一个父节点。
#
# 【图示推演】
# 以树 1 -> [3->[5, 6], 2, 4] 为例：
#   序列化: 写入根 「1」, 1入队
#     弹出 1: 写入孩子「3,2,4」并入队, 补结束符「#」
#     弹出 3: 写入孩子「5,6」并入队, 补结束符「#」
#     弹出 2, 4, 5, 6: 各无孩子 -> 分别写入「#」
#     结果串: 「1,3,2,4,#,5,6,#,#,#,#,#」
#
# 【复杂度分析】
# 时间复杂度：O(n)，序列化与反序列化各自访问每个节点及分隔符一次。
# 空间复杂度：O(n)，队列与序列化缓冲均需 O(n) 空间。
# ============================================================================

"""
# Definition for a Node.
class Node(object):
    def __init__(self, val: Optional[int] = None, children: Optional[list['Node']] = None):
        self.val = val
        self.children = children
"""


class Codec:
    def serialize(self, root: 'Node') -> str:
        if root is None:
            return ''
        ans = [str(root.val)]
        q = deque([root])
        while q:
            node = q.popleft()
            # 逐个写出当前节点的孩子值并将其加入 BFS 队列
            for child in node.children or []:
                ans.append(str(child.val))
                q.append(child)
            # 追加「#」表示该节点的孩子列表结束
            ans.append('#')
        return ','.join(ans)

    def deserialize(self, data: str) -> 'Node':
        if not data:
            return None
        vals = data.split(',')
        root = Node(int(vals[0]), [])
        q = deque([root])
        i = 1
        while q:
            node = q.popleft()
            # 反序列化时循环读取直到「#」，把子节点挂回父节点并入队
            while vals[i] != '#':
                child = Node(int(vals[i]), [])
                node.children.append(child)
                q.append(child)
                i += 1
            # 跳过「#」分隔符继续恢复下一个节点
            i += 1
        return root


# Your Codec object will be instantiated and called as such:
# codec = Codec()
# codec.deserialize(codec.serialize(root))
