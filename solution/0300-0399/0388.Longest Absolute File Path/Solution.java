// clang-format off
// ============================================================================
// 388. 文件的最长绝对路径 - 方法一：栈模拟目录层级
//
// 【题目描述】
// 假设有一个同时存储文件和目录的文件系统。下图展示了文件系统的一个示例：
//
// [图示见题面]
//
// 这里将 dir 作为根目录中的唯一目录。dir 包含两个子目录 subdir1 和 subdir2 。subdir1 包含文件 file1.ext 和子目录 subsubdir1；subdir2 包含子目录 subsubdir2，该子目录下包含文件 file2.ext 。
//
// 在文本格式中，如下所示(⟶表示制表符)：
//
// dir
// ⟶ subdir1
// ⟶ ⟶ file1.ext
// ⟶ ⟶ subsubdir1
// ⟶ subdir2
// ⟶ ⟶ subsubdir2
// ⟶ ⟶ ⟶ file2.ext
//
// 如果是代码表示，上面的文件系统可以写为 "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext" 。'\n' 和 '\t' 分别是换行符和制表符。
//
// 文件系统中的每个文件和文件夹都有一个唯一的 绝对路径 ，即必须打开才能到达文件/目录所在位置的目录顺序，所有路径用 '/' 连接。上面例子中，指向 file2.ext 的 绝对路径 是 "dir/subdir2/subsubdir2/file2.ext" 。每个目录名由字母、数字和/或空格组成，每个文件名遵循 name.extension 的格式，其中 name 和 extension由字母、数字和/或空格组成。
//
// 给定一个以上述格式表示文件系统的字符串 input ，返回文件系统中 指向 文件 的 最长绝对路径 的长度 。 如果系统中没有文件，返回 0。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext"
// 输出：20
// 解释：只有一个文件，绝对路径为 "dir/subdir2/file.ext" ，路径长度 20
//
// 示例 2：
//
// [图示见题面]
//
// 输入：input = "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext"
// 输出：32
// 解释：存在两个文件：
// "dir/subdir1/file1.ext" ，路径长度 21
// "dir/subdir2/subsubdir2/file2.ext" ，路径长度 32
// 返回 32 ，因为这是最长的路径
//
// 示例 3：
//
// 输入：input = "a"
// 输出：0
// 解释：不存在任何文件
//
// 示例 4：
//
// 输入：input = "file1.txt\nfile2.txt\nlongfile.txt"
// 输出：12
// 解释：根目录下有 3 个文件。
// 因为根目录中任何东西的绝对路径只是名称本身，所以答案是 "longfile.txt" ，路径长度为 12
//
// 提示：
//
// - 1 <= input.length <= 10^4
//
// - input 可能包含小写或大写的英文字母，一个换行符 '\n'，一个制表符 '\t'，一个点 '.'，一个空格 ' '，和数字。
//
// 【算法思路】
// 输入字符串按 '\n' 分行，每行开头的 '\t' 数量 ident 代表当前目录或文件的深度（0 表示根目录层）。
// 用栈 stk 顺序维护从根目录到当前父目录各层的绝对路径长度：
// 1）统计当前行的制表符个数 ident，随后扫描至换行或串尾，统计本节点名称长度 cur，若包含 '.' 则标记为文件 isFile；
// 2）将栈顶回退到深度 ident：当 stk.size() > ident 时不断弹栈（相当于返回上级目录）；
// 3）若此时栈非空，说明存在父目录，当前路径总长度为 父目录路径长度 + 1 (斜杠 '/') + cur；
// 4）若是目录（!isFile），将 cur 压栈供子项使用；若是文件，则用 cur 更新最长文件绝对路径长度 ans。
//
// 【图示推演】
// 示例 input = 「dir\n\tsubdir1\n\t\tfile1.ext\n\tsubdir2\n\t\tfile2.ext」：
//   「dir」       (ident=0, 目录, len=3)  -> stk=[3]
//   「\tsubdir1」 (ident=1, 目录, len=7)  -> cur=3+1+7=11 -> stk=[3, 11]
//   「\t\tfile1.ext」(ident=2, 文件, len=9)-> cur=11+1+9=21 -> ans=21
//   「\tsubdir2」 (ident=1, 目录, len=7)  -> 弹出至 size==1 (stk=[3]) -> cur=3+1+7=11 -> stk=[3, 11]
//   「\t\tfile2.ext」(ident=2, 文件, len=9)-> cur=11+1+9=21 -> ans=21。
//
// 【复杂度分析】
// 时间复杂度：O(n)，字符串每个字符仅扫描一次，栈操作总计 O(n)；空间复杂度：O(n)，栈深度不超过最大目录深度。
// ============================================================================
// clang-format on

class Solution {
    public int lengthLongestPath(String input) {
        int i = 0;
        int n = input.length();
        int ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        while (i < n) {
            int ident = 0;
            // 统计制表符数量 ident，即当前条目的树深度
            for (; input.charAt(i) == '\t'; i++) {
                ident++;
            }

            int cur = 0;
            boolean isFile = false;
            // 扫描本行名称长度，遇到 '.' 即认定为文件
            for (; i < n && input.charAt(i) != '\n'; i++) {
                cur++;
                if (input.charAt(i) == '.') {
                    isFile = true;
                }
            }
            i++;

            // popd
            // 弹出多于 ident 层的历史目录路径，回到当前条目的父目录
            while (!stack.isEmpty() && stack.size() > ident) {
                stack.pop();
            }

            // 加上父路径长度以及 1 个斜杠分隔符
            if (stack.size() > 0) {
                cur += stack.peek() + 1;
            }

            // pushd
            // 目录入栈保留，文件则更新全局最长绝对路径 ans
            if (!isFile) {
                stack.push(cur);
                continue;
            }

            ans = Math.max(ans, cur);
        }
        return ans;
    }
}