package org.example;

import org.example.DAO.PacienteDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class Main {
    static Scanner SC = new Scanner(System.in);
    public static void main(String[] args){
        inicio();
    }

    public static void inicio(){
        while (true){
            System.out.println("""
                =-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
                | Olá, bem vindo ao sistema de gestão de atendimentos, o que fara hoje? |
                =-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
                
                1 - Adicionar paciente
                2 - Adicionar medico
                3 - Agendar Consulta
                4 - Registrar Consulta como Realizada
                5 - Cancelar Consulta
                6 - Registrar Internação
                7 - Dar Alta ao Paciente
                8 - Registrar Evento no Histórico do Paciente
                9 - Listar Todas as Consultas (com Médico e Paciente)
                10 - Listar Internações Ativas
                11 - Relatório: Total de Consultas por Médico
                12 - Relatório: Médicos com Maior Faturamento
                13 - Relatório: Pacientes com Mais Consultas
                14 - Relatório: Internações por Cidade
                15 - Buscar Paciente por CPF
                16 - Excluir Consulta (com validação)
                17 - Excluir Médico (verificar dependência)
                18 - Excluir Paciente (verificar dependência)
                0 - Sair
                
                """);

            int opcao = SC.nextInt();
            switch (opcao){

                case 1: {
                    adicionarPaciente();
                    break;
                }

                case 2: {
                    adicionarMedico();
                    break;
                }

                case 3: {
                    agendarConsulta();
                    break;
                }

                case 4: {
                    registrarConsultaRealizada();
                    break;
                }

                case 5: {
                    cancelarConsulta();
                    break;
                }

                case 6: {
                    registrarInternacao();
                    break;
                }

                case 7: {
                    darAltaPaciente();
                    break;
                }

                case 8: {
                    registrarHistoricoPaciente();
                    break;
                }

                case 9: {
                    listarConsultas();
                    break;
                }

                case 10: {
                    listarInternacoesAtivas();
                    break;
                }

                case 11: {
                    relatorioTotalConsultasPorMedico();
                    break;
                }

                case 12: {
                    relatorioMedicosMaiorFaturamento();
                    break;
                }

                case 13: {
                    relatorioPacientesComMaisConsultas();
                    break;
                }

                case 14: {
                    relatorioInternacoesPorCidade();
                    break;
                }

                case 15: {
                    buscarPacientePorCpf();
                    break;
                }

                case 16: {
                    excluirConsulta();
                    break;
                }

                case 17: {
                    excluirMedico();
                    break;
                }

                case 18: {
                    excluirPaciente();
                    break;
                }

                case 0: {
                    System.out.println("Encerrando sistema...");
                    System.exit(0);
                    break;
                }

                default: {
                    System.out.println("Opção inválida!");
                    break;
                }


            }
        }
    }

    public static void adicionarPaciente(){
        SC.nextLine();

        System.out.println("Informe o nome do paciente:");
        String nome = SC.nextLine();

        System.out.println("Informe o CPF do paciente:");
        String cpf = SC.nextLine();

        LocalDate dataNascimento = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (dataNascimento == null) {
            try {
                System.out.print("Informe a data de nascimento (dd/MM/yyyy): ");
                String dataTexto = SC.nextLine();
                dataNascimento = LocalDate.parse(dataTexto, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido! Use o padrão dd/MM/yyyy.");
            }
        }

        System.out.println("Informe o nome da cidade do paciente");
        String cidade = SC.nextLine();

        System.out.println("informe o estado do paciente (Somente a sigla do estado ex: SC ou SP");
        String estado = SC.nextLine();

        var dao = new PacienteDAO();

        try {
            dao.cadastrarPaciente(nome, cpf, dataNascimento, cidade, estado);
            System.out.println("Paciente cadastrado com sucesso");
        }catch (SQLException e){
            System.out.println("Ocorreu um erro com o banco de dados");
            e.printStackTrace();
        }
    }

    public static void adicionarMedico(){
        SC.nextLine();
        System.out.println("Informe o nome do medico");
        String nome = SC.nextLine();
        System.out.println("Informe o crm do medico");
        String crm = SC.nextLine();
        System.out.println("informe a especialidade do medico");
        String especialidade = SC.nextLine();
        System.out.println("informe a cidade a qual o medico atua");
        String cidadeAtuacao = SC.nextLine();

        var dao = new MedicoDAO();

        try {
            dao.cadastrarMedico(nome, crm, especialidade, cidadeAtuacao);
            System.out.println("Medico cadastrado com sucesso");
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}