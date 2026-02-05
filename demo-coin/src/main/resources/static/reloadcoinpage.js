function ReloadCoinPage() {
  const $status = $("#status")
  const $body = $("#coinBody")

  $status.text("Loading...")
  $("#refreshButton").prop("disabled", true);

  $.ajax({
    url: "/refresh",
    method: "GET",
    dataType: "json",
    timeout: 2000,
    success: function (coins) {
      $body.empty();
      if (!coins || coins.length === 0) {
        $body.append('<tr><td>No coins available</td></tr>')
        $status.text("No coins available")
        return;
      }
      coins.forEach((coin) => {
        const row = `
        <tr class="coinRow">
          <td><img src="${coin.image}" alt="${coin.id}" width="32" height="32"> ${coin.name} ${coin.symbol}</td>
          <td>${coin.current_price}</td>
          <td>${coin.price_change_percentage_24h}</td>
          <td>${coin.last_updated}</td>
        </tr>`;
        $body.append(row);
      });
      $status.text(`Loaded ${coins.length} coins successfully`);
    },
    error: function (xhr, status, error) {
      console.error("Error fetching coin data:", error);
      $status.text("Error loading data");
    },
    complete: function () {
      $("#refreshButton").prop("disabled", false);
    }
  });
}


