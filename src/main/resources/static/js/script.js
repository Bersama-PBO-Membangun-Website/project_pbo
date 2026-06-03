document.addEventListener("DOMContentLoaded", function () {
    handleSearch();
    handleEditModal();
    handleCheckoutModal();
    handleDeleteConfirmation();
    handleNotification();
});

function handleSearch() {
    const searchInput = document.getElementById("searchInput");
    const table = document.getElementById("smartphoneTable");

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

function handleEditModal() {
    const editButtons = document.querySelectorAll(".btn-edit");
    const editForm = document.getElementById("editForm");

    const editMerek = document.getElementById("editMerek");
    const editType = document.getElementById("editType");
    const editStorage = document.getElementById("editStorage");
    const editRam = document.getElementById("editRam");
    const editGaming = document.getElementById("editGaming");
    const editRefreshRate = document.getElementById("editRefreshRate");
    const editHarga = document.getElementById("editHarga");
    const editStok = document.getElementById("editStok");

    if (!editForm) return;

    editButtons.forEach(button => {
        button.addEventListener("click", function () {
            const id = this.getAttribute("data-id");
            const merek = this.getAttribute("data-merek");
            const type = this.getAttribute("data-type");
            const storage = this.getAttribute("data-storage");
            const ram = this.getAttribute("data-ram");
            const gaming = this.getAttribute("data-gaming");
            const refreshRate = this.getAttribute("data-refresh-rate");
            const harga = this.getAttribute("data-harga");
            const stok = this.getAttribute("data-stok");

            editForm.setAttribute("action", "/smartphone/update/" + id);

            editMerek.value = merek || "";
            editType.value = type || "";
            editStorage.value = storage || 0;
            editRam.value = ram || 0;
            editGaming.value = gaming || 0;
            editRefreshRate.value = refreshRate || 0;
            editHarga.value = harga || 0;
            editStok.value = stok || 0;
        });
    });
}

function handleCheckoutModal() {
    const checkoutButtons = document.querySelectorAll(".btn-checkout");
    const checkoutForm = document.getElementById("checkoutForm");

    const checkoutSmartphoneName = document.getElementById("checkoutSmartphoneName");
    const checkoutCurrentStock = document.getElementById("checkoutCurrentStock");
    const checkoutJumlah = document.getElementById("checkoutJumlah");

    if (!checkoutForm) return;

    checkoutButtons.forEach(button => {
        button.addEventListener("click", function () {
            const id = this.getAttribute("data-id");
            const merek = this.getAttribute("data-merek");
            const type = this.getAttribute("data-type");
            const stok = this.getAttribute("data-stok");

            checkoutForm.setAttribute("action", "/smartphone/checkout/" + id);

            checkoutSmartphoneName.value = (merek || "") + " - " + (type || "");
            checkoutCurrentStock.value = stok || 0;
            checkoutJumlah.value = "";
            checkoutJumlah.setAttribute("max", stok || 0);
        });
    });

    checkoutForm.addEventListener("submit", function (event) {
        const jumlah = parseInt(checkoutJumlah.value || "0");
        const stok = parseInt(checkoutCurrentStock.value || "0");

        if (jumlah <= 0) {
            event.preventDefault();

            Swal.fire({
                title: "Gagal!",
                text: "Jumlah checkout harus lebih dari 0.",
                icon: "error",
                confirmButtonText: "OK",
                confirmButtonColor: "#dc3545",
                background: "#0f172a",
                color: "#ffffff"
            });

            return;
        }

        if (jumlah > stok) {
            event.preventDefault();

            Swal.fire({
                title: "Gagal!",
                text: "Jumlah checkout tidak boleh melebihi stok tersedia.",
                icon: "error",
                confirmButtonText: "OK",
                confirmButtonColor: "#dc3545",
                background: "#0f172a",
                color: "#ffffff"
            });
        }
    });
}

function handleDeleteConfirmation() {
    const deleteForms = document.querySelectorAll(".delete-form");

    deleteForms.forEach(form => {
        form.addEventListener("submit", function (event) {
            event.preventDefault();

            Swal.fire({
                title: "Apakah Anda yakin ingin menghapus data ini?",
                text: "Data yang sudah dihapus tidak bisa dikembalikan.",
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

function handleNotification() {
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