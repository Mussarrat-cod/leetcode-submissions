class Solution:
    def missingInteger(self, nums: List[int]) -> int:
        n = len(nums)

        # Find sum of the longest consecutive prefix
        total = nums[0]

        for i in range(1, n):
            if nums[i] == nums[i - 1] + 1:
                total += nums[i]
            else:
                break

        # Find the smallest integer >= total that is not in nums
        while total in nums:
            total += 1

        return total