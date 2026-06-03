document.addEventListener("DOMContentLoaded", function () {
    handleLogSearch();
    handleDeleteLogConfirmation();
    handleStockLogNotification();
});

function handleLogSearch() {
    const searchInput = document.getElementById("searchLogInput");
    const table = document.getElementById("stockLogTable");

    if (!searchInput || !table) return;

    searchInput.addEventListener("keyup", function () {
        const keyword = searchInput.value.toLowerCase();
        const rows = table.querySelectorAll("tbody tr");

        rows.forEach(row => {
            const rowText = row.innerText.toLowerCase();
            row.style.display = rowText.includes(keyword) ? "" : "none";
        });
    });
}

function handleDeleteLogConfirmation() {
    const deleteForms = document.querySelectorAll(".delete-log-form");

    deleteForms.forEach(form => {
        form.addEventListener("submit", function (event) {
            event.preventDefault();

            Swal.fire({
                title: "Apakah Anda yakin ingin menghapus riwayat ini?",
                text: "Riwayat akan dihapus dari tabel log.",
                icon: "warning",
                showCancelButton: true,
                confirmButtonText: "Yes",
                cancelButtonText: "No",
                confirmButtonColor: "#dc3545",
                cancelButtonColor: "#64748b",
                background: "#0f172a",
                color: "#ffffff"
            }).then((result) => {
                if (result.isConfirmed) {
                    form.submit();
                }
            });
        });
    });
}

function handleStockLogNotification() {
    const successInput = document.getElementById("successMessage");
    const errorInput = document.getElementById("errorMessage");

    const successMessage = successInput ? successInput.value : "";
    const errorMessage = errorInput ? errorInput.value : "";

    if (successMessage && successMessage.trim() !== "") {
        Swal.fire({
            title: "Berhasil!",
            text: successMessage,
            icon: "success",
            confirmButtonText: "OK",
            confirmButtonColor: "#2563eb",
            background: "#0f172a",
            color: "#ffffff"
        });
    }

    if (errorMessage && errorMessage.trim() !== "") {
        Swal.fire({
            title: "Gagal!",
            text: errorMessage,
            icon: "error",
            confirmButtonText: "OK",
            confirmButtonColor: "#dc3545",
            background: "#0f172a",
            color: "#ffffff"
        });
    }
}