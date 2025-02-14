<template>
    <div class="course-container">
        <div class="course">
            <p class="text">课程推荐</p>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.course-container {
    display: flex;
    width: 100%;
    justify-content: center;
    .course {
        width: 88%;
        background-color: white;
        border-radius: 15px;
        padding: 3%;
        padding-top: 0%;
        .text {
            font-size: 16px;
            font-weight: bolder;
        }
        .image {
            display: flex;
            .name {
                margin: 3%;
                font-size: 15px;
            }
        }
    }
}
</style>