package redempt.betabarrels;

import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryType.SlotType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MenuType;

/**
 * A minimal, non-interactive view used only to fire a fake {@link org.bukkit.event.inventory.InventoryOpenEvent}
 * so protection plugins can veto barrel interactions. Since Paper 1.21 {@link InventoryView} is an interface.
 */
public class BarrelInventoryView implements InventoryView {
	
	private Player player;
	private Inventory inv;
	private ItemStack cursor;
	
	public BarrelInventoryView(Player player, Inventory inv) {
		this.player = player;
		this.inv = inv;
	}
	
	@Override
	public Inventory getTopInventory() {
		return inv;
	}
	
	@Override
	public Inventory getBottomInventory() {
		return player.getInventory();
	}
	
	@Override
	public HumanEntity getPlayer() {
		return player;
	}
	
	@Override
	public InventoryType getType() {
		return InventoryType.BARREL;
	}
	
	@Override
	public void setItem(int slot, ItemStack item) {
		Inventory inventory = getInventory(slot);
		if (inventory != null) {
			inventory.setItem(convertSlot(slot), item);
		}
	}
	
	@Override
	public ItemStack getItem(int slot) {
		Inventory inventory = getInventory(slot);
		return inventory == null ? null : inventory.getItem(convertSlot(slot));
	}
	
	@Override
	public void setCursor(ItemStack item) {
		this.cursor = item;
	}
	
	@Override
	public ItemStack getCursor() {
		return cursor;
	}
	
	@Override
	public Inventory getInventory(int rawSlot) {
		if (rawSlot < 0) {
			return null;
		}
		return rawSlot < inv.getSize() ? inv : getBottomInventory();
	}
	
	@Override
	public int convertSlot(int rawSlot) {
		return rawSlot < inv.getSize() ? rawSlot : rawSlot - inv.getSize();
	}
	
	@Override
	public SlotType getSlotType(int slot) {
		return slot < inv.getSize() ? SlotType.CONTAINER : SlotType.QUICKBAR;
	}
	
	@Override
	public void open() {}
	
	@Override
	public void close() {}
	
	@Override
	public int countSlots() {
		return inv.getSize() + getBottomInventory().getSize();
	}
	
	@Override
	public boolean setProperty(Property prop, int value) {
		return false;
	}
	
	@Override
	public String getTitle() {
		return "Barrel";
	}
	
	@Override
	public String getOriginalTitle() {
		return "Barrel";
	}
	
	@Override
	public void setTitle(String title) {}
	
	@Override
	public MenuType getMenuType() {
		return MenuType.GENERIC_9X3;
	}
	
}
