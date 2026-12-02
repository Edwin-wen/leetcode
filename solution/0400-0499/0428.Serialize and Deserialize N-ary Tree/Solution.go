// ============================================================================
// 428. 序列化和反序列化 N 叉树 - 方法一：层序遍历 + 孩子结束哨兵
//
// 【算法思路】
// N 叉树每个节点的孩子数量不固定，直接输出层序值无法区分每个孩子归属于哪一个父节点。
// 序列化时先记录根节点值并入队；每当出队一个节点，将其所有孩子的值依次加入结果并入队，随后追加特殊分隔符「#」标记该节点的孩子列表到此结束，最终以逗号拼接。
// 反序列化时按逗号切分字符串，创建根节点入队；每当出队一个节点，连续读取后续元素构建子节点并入队，直到遇见「#」才切换到队列中的下一个父节点。
//
// 【图示推演】
// 以树 1 -> [3->[5, 6], 2, 4] 为例：
//   序列化: 写入根 「1」, 1入队
//     弹出 1: 写入孩子「3,2,4」并入队, 补结束符「#」
//     弹出 3: 写入孩子「5,6」并入队, 补结束符「#」
//     弹出 2, 4, 5, 6: 各无孩子 -> 分别写入「#」
//     结果串: 「1,3,2,4,#,5,6,#,#,#,#,#」
//
// 【复杂度分析】
// 时间复杂度：O(n)，序列化与反序列化各自访问每个节点及分隔符一次。
// 空间复杂度：O(n)，队列与序列化缓冲均需 O(n) 空间。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Children []*Node
 * }
 */

type Codec struct {
}

func Constructor() *Codec {
	return &Codec{}
}

func (this *Codec) serialize(root *Node) string {
	if root == nil {
		return ""
	}
	ans := []string{strconv.Itoa(root.Val)}
	q := []*Node{root}
	for len(q) > 0 {
		node := q[0]
		q = q[1:]
		// 遍历当前父节点的所有子节点，记录值并加入层序队列
		for _, child := range node.Children {
			ans = append(ans, strconv.Itoa(child.Val))
			q = append(q, child)
		}
		// 追加「#」标识该父节点的子节点序列结束
		ans = append(ans, "#")
	}
	return strings.Join(ans, ",")
}

func (this *Codec) deserialize(data string) *Node {
	if data == "" {
		return nil
	}
	vals := strings.Split(data, ",")
	v, _ := strconv.Atoi(vals[0])
	root := &Node{Val: v}
	q := []*Node{root}
	i := 1
	for len(q) > 0 {
		node := q[0]
		q = q[1:]
		// 遇到「#」之前的元素均属于当前出队节点的子节点
		for i < len(vals) && vals[i] != "#" {
			v, _ = strconv.Atoi(vals[i])
			child := &Node{Val: v}
			node.Children = append(node.Children, child)
			q = append(q, child)
			i++
		}
		// 跳过结束符「#」，准备读取队列下一个节点的孩子列表
		i++
	}
	return root
}

/**
 * Your Codec object will be instantiated and called as such:
 * obj := Constructor();
 * data := obj.serialize(root);
 * ans := obj.deserialize(data);
 */
