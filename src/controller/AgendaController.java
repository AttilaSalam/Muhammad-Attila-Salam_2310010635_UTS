/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import model.Agenda;
import model.AgendaDAO;
import view.AgendaPribadiFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Date;
import java.text.ParseException;

public class AgendaController {

    private AgendaPribadiFrame view;
    private DefaultTableModel model;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
    private AgendaDAO dao = new AgendaDAO();

    public AgendaController(AgendaPribadiFrame view) {
        this.view = view;
        this.model = (DefaultTableModel) view.getTblKegiatan().getModel();
        loadData();
    }

    public void loadData() {
        model.setRowCount(0);

        try {
            List<Agenda> list = dao.getAll();
            for (Agenda a : list) {
                model.addRow(new Object[]{
                        a.getTanggal(),
                        a.getWaktu(),
                        a.getJudul(),
                        a.getKeterangan()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Gagal load data: " + e.getMessage());
        }
    }

    public void tambah() {
        try {
            if (view.getTxtTanggal().getDate() == null) {
                JOptionPane.showMessageDialog(view, "Tanggal belum dipilih!");
                return;
            }

            String tanggal = sdf.format(view.getTxtTanggal().getDate());
            String waktu = view.getTxtWaktu().getText();
            String judul = view.getTxtJudul().getText();
            String ket = view.getTxtKeterangan().getText();

            Agenda a = new Agenda(tanggal, waktu, judul, ket);
            dao.insert(a);

            JOptionPane.showMessageDialog(view, "Data berhasil disimpan");
            loadData();
            clearForm();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Gagal simpan: " + e.getMessage());
        }
    }

    public void edit() {
        int row = view.getTblKegiatan().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data dulu!");
            return;
        }

        try {
            Agenda oldA = new Agenda(
                    model.getValueAt(row, 0).toString(),
                    model.getValueAt(row, 1).toString(),
                    model.getValueAt(row, 2).toString(),
                    model.getValueAt(row, 3).toString()
            );

            Agenda newA = new Agenda(
                    sdf.format(view.getTxtTanggal().getDate()),
                    view.getTxtWaktu().getText(),
                    view.getTxtJudul().getText(),
                    view.getTxtKeterangan().getText()
            );

            dao.update(oldA, newA);
            loadData();
            clearForm();

            JOptionPane.showMessageDialog(view, "Data berhasil diupdate");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Gagal update: " + e.getMessage());
        }
    }

    public void hapus() {
        int row = view.getTblKegiatan().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data dulu!");
            return;
        }

        try {
            Agenda a = new Agenda(
                    model.getValueAt(row, 0).toString(),
                    model.getValueAt(row, 1).toString(),
                    model.getValueAt(row, 2).toString(),
                    model.getValueAt(row, 3).toString()
            );

            dao.delete(a);
            loadData();
            clearForm();

            JOptionPane.showMessageDialog(view, "Data berhasil dihapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Gagal hapus: " + e.getMessage());
        }
    }
    
    public void tampilKeForm(int row) {
    if (row < 0) return;

    try {
        String tanggalStr = model.getValueAt(row, 0).toString();
        String waktu = model.getValueAt(row, 1).toString();
        String judul = model.getValueAt(row, 2).toString();
        String keterangan = model.getValueAt(row, 3).toString();

        Date tanggal = sdf.parse(tanggalStr);
        view.getTxtTanggal().setDate(tanggal);

        view.getTxtWaktu().setText(waktu);
        view.getTxtJudul().setText(judul);
        view.getTxtKeterangan().setText(keterangan);

    } catch (ParseException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(view, "Format tanggal tidak valid: " + ex.getMessage());
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(view, "Gagal tampilkan data: " + ex.getMessage());
    }
}

    public void clearForm() {
        view.getTxtTanggal().setDate(null);
        view.getTxtWaktu().setText("");
        view.getTxtJudul().setText("");
        view.getTxtKeterangan().setText("");
    }
}

