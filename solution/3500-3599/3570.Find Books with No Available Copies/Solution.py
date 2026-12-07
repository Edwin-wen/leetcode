# ============================================================================
# 3570. 查找无可用副本的书籍 - 方法一：分组统计 + 连接查询
# 【算法思路】
# 「无可用副本」等价于某本书当前未归还（return_date 为 NULL）的借阅记录数恰好等于该书的总副本数 total_copies。
# 先筛选未归还记录并按 book_id 分组计数得到 current_borrowers，再与 library_books 内连接并过滤 current_borrowers == total_copies，最后按借阅数降序、书名升序排序输出。
# 【图示推演】
# borrowing_records 过滤 return_date IS NULL -> 按 book_id 分组计数得 T(book_id, current_borrowers)
# library_books ⋈ T (ON book_id) -> 筛 current_borrowers = total_copies
# 按 current_borrowers DESC, title ASC 排序输出指定 6 列。
# 【复杂度分析】
# 时间复杂度：O(M + N log N)，M 为借阅记录数，N 为书籍数（主要开销在分组聚合、连接与结果排序）。
# 空间复杂度：O(N)，用于存储按书籍聚合后的借阅计数中间结果。
# ============================================================================

import pandas as pd


def find_books_with_no_available_copies(
    library_books: pd.DataFrame, borrowing_records: pd.DataFrame
) -> pd.DataFrame:
    current_borrowers = (
        # 筛选 return_date 为空的未归还借阅记录并按 book_id 统计当前借阅数
        borrowing_records[borrowing_records["return_date"].isna()]
        .groupby("book_id")
        .size()
        .rename("current_borrowers")
        .reset_index()
    )

    # 与图书信息表按 book_id 内连接
    merged = library_books.merge(current_borrowers, on="book_id", how="inner")
    # 过滤出当前借阅数等于总副本数的无可用副本书籍
    fully_borrowed = merged[merged["current_borrowers"] == merged["total_copies"]]
    # 按当前借阅数降序、书名升序排列
    fully_borrowed = fully_borrowed.sort_values(
        by=["current_borrowers", "title"], ascending=[False, True]
    )

    cols = [
        "book_id",
        "title",
        "author",
        "genre",
        "publication_year",
        "current_borrowers",
    ]
    return fully_borrowed[cols].reset_index(drop=True)
